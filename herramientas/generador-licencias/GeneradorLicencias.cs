// Generador de licencias del Navegador Seguro FMUES (Windows, .NET Framework 4.x).
// Se compila con el csc de .NET Framework (C# 5): no usar sintaxis más nueva.
//
// La llave PRIVADA se crea en esta PC la primera vez y se guarda en
//   Documentos\NavegadorSeguro-licencias\llave-privada.xml
// Nunca va dentro del .exe ni en el repositorio. Sin ella no se pueden emitir licencias:
// haz copia de seguridad igual que con la llave de firma del APK.

using System;
using System.Collections.Generic;
using System.Drawing;
using System.Drawing.Drawing2D;
using System.Globalization;
using System.IO;
using System.Net.Mail;
using System.Runtime.InteropServices;
using System.Security.Cryptography;
using System.Text;
using System.Text.RegularExpressions;
using System.Windows.Forms;

[assembly: System.Reflection.AssemblyTitle("Generador de licencias - Navegador Seguro FMUES")]
[assembly: System.Reflection.AssemblyProduct("Navegador Seguro FMUES")]
[assembly: System.Reflection.AssemblyDescription("Emite licencias .safelicense para el Navegador Seguro")]
[assembly: System.Reflection.AssemblyVersion("1.0.0.0")]
[assembly: System.Reflection.AssemblyFileVersion("1.0.0.0")]

namespace NavegadorSeguroLicencias
{
    // ------------------------------------------------------------------------------------
    // Formato y firma (debe coincidir con Licencia.java de la app)
    // ------------------------------------------------------------------------------------
    public sealed class DatosLicencia
    {
        public string Institucion;
        public string Correo;
        public DateTime EmitidaUtc;
        public DateTime? VenceUtc;
        public string Id;
    }

    public static class Formato
    {
        public const string Cabecera = "NAVEGADOR-SEGURO-FMUES-LICENCIA-V1";
        static readonly string[] Campos = { "institucion", "correo", "emitida", "vence", "id" };

        public static string FechaIso(DateTime utc)
        {
            return utc.ToString("yyyy-MM-dd'T'HH:mm:ss'Z'", CultureInfo.InvariantCulture);
        }

        public static string Cuerpo(DatosLicencia d)
        {
            string[] valores = {
                Limpiar(d.Institucion), Limpiar(d.Correo), FechaIso(d.EmitidaUtc),
                d.VenceUtc.HasValue ? FechaIso(d.VenceUtc.Value) : "sin-vencimiento", d.Id
            };
            StringBuilder sb = new StringBuilder(Cabecera);
            for (int i = 0; i < Campos.Length; i++)
            {
                sb.Append('\n').Append(Campos[i]).Append(": ").Append(valores[i]);
            }
            return sb.ToString();
        }

        public static string Limpiar(string s)
        {
            return Regex.Replace(s ?? "", @"[\r\n\t]+", " ").Trim();
        }

        public static RSACryptoServiceProvider Rsa(string xml)
        {
            // 24 = PROV_RSA_AES: proveedor con SHA-256 en cualquier Windows.
            CspParameters p = new CspParameters(24);
            p.Flags = CspProviderFlags.CreateEphemeralKey;
            RSACryptoServiceProvider rsa = new RSACryptoServiceProvider(p);
            rsa.PersistKeyInCsp = false;
            rsa.FromXmlString(xml);
            return rsa;
        }

        public static string Firmar(DatosLicencia d, string llavePrivadaXml)
        {
            string cuerpo = Cuerpo(d);
            byte[] datos = new UTF8Encoding(false).GetBytes(cuerpo);
            using (RSACryptoServiceProvider rsa = Rsa(llavePrivadaXml))
            {
                byte[] firma = rsa.SignData(datos, CryptoConfig.MapNameToOID("SHA256"));
                if (!rsa.VerifyData(datos, CryptoConfig.MapNameToOID("SHA256"), firma))
                {
                    throw new CryptographicException("La firma generada no se pudo comprobar.");
                }
                return cuerpo + "\nfirma: " + Convert.ToBase64String(firma) + "\n";
            }
        }

        /// Verifica formato y firma. Devuelve null y un mensaje si no es válida.
        public static DatosLicencia Verificar(string texto, string llavePublicaXml, out string error)
        {
            error = null;
            List<string> lineas = new List<string>();
            foreach (string l in (texto ?? "").Replace("﻿", "").Replace("\r", "\n").Split('\n'))
            {
                string t = l.Trim();
                if (t.Length > 0) lineas.Add(t);
            }
            if (lineas.Count < 7 || lineas[0] != Cabecera)
            {
                error = "El archivo no es una licencia del Navegador Seguro.";
                return null;
            }
            string[] valores = new string[Campos.Length];
            StringBuilder firmado = new StringBuilder(Cabecera);
            for (int i = 0; i < Campos.Length; i++)
            {
                string pref = Campos[i] + ":";
                if (!lineas[i + 1].StartsWith(pref, StringComparison.OrdinalIgnoreCase))
                {
                    error = "La licencia está incompleta (falta \"" + Campos[i] + "\").";
                    return null;
                }
                valores[i] = lineas[i + 1].Substring(pref.Length).Trim();
                firmado.Append('\n').Append(Campos[i]).Append(": ").Append(valores[i]);
            }
            if (!lineas[6].StartsWith("firma:", StringComparison.OrdinalIgnoreCase))
            {
                error = "La licencia no tiene firma.";
                return null;
            }
            StringBuilder firmaB64 = new StringBuilder(lineas[6].Substring(6));
            for (int i = 7; i < lineas.Count; i++) firmaB64.Append(lineas[i]);
            byte[] firma;
            try { firma = Convert.FromBase64String(Regex.Replace(firmaB64.ToString(), @"\s", "")); }
            catch (FormatException) { error = "La firma está dañada."; return null; }
            bool ok;
            using (RSACryptoServiceProvider rsa = Rsa(llavePublicaXml))
            {
                ok = rsa.VerifyData(new UTF8Encoding(false).GetBytes(firmado.ToString()), CryptoConfig.MapNameToOID("SHA256"), firma);
            }
            if (!ok)
            {
                error = "La licencia no es auténtica, fue modificada o se emitió con otras llaves.";
                return null;
            }
            DatosLicencia d = new DatosLicencia();
            d.Institucion = valores[0];
            d.Correo = valores[1];
            d.EmitidaUtc = DateTime.ParseExact(valores[2], "yyyy-MM-dd'T'HH:mm:ss'Z'", CultureInfo.InvariantCulture, DateTimeStyles.AdjustToUniversal | DateTimeStyles.AssumeUniversal);
            if (valores[3].Equals("sin-vencimiento", StringComparison.OrdinalIgnoreCase)) d.VenceUtc = null;
            else d.VenceUtc = DateTime.ParseExact(valores[3], "yyyy-MM-dd'T'HH:mm:ss'Z'", CultureInfo.InvariantCulture, DateTimeStyles.AdjustToUniversal | DateTimeStyles.AssumeUniversal);
            d.Id = valores[4];
            return d;
        }

        public static string Huella(string llavePublicaXml)
        {
            Match m = Regex.Match(llavePublicaXml, "<Modulus>\\s*([^<]+?)\\s*</Modulus>");
            if (!m.Success) return "----";
            byte[] h;
            using (SHA256 sha = SHA256.Create()) h = sha.ComputeHash(Convert.FromBase64String(m.Groups[1].Value));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 8; i++)
            {
                if (i > 0 && i % 2 == 0) sb.Append('-');
                sb.Append(h[i].ToString("X2"));
            }
            return sb.ToString();
        }
    }

    // ------------------------------------------------------------------------------------
    // Archivos de la PC del administrador
    // ------------------------------------------------------------------------------------
    public static class Almacen
    {
        public static string Carpeta
        {
            get { return Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.MyDocuments), "NavegadorSeguro-licencias"); }
        }
        public static string LlavePrivada { get { return Path.Combine(Carpeta, "llave-privada.xml"); } }
        public static string LlavePublica { get { return Path.Combine(Carpeta, "llave-publica.txt"); } }
        public static string Historial { get { return Path.Combine(Carpeta, "historial.csv"); } }
        public static string Emitidas { get { return Path.Combine(Carpeta, "licencias-emitidas"); } }

        public static bool HayLlaves() { return File.Exists(LlavePrivada); }

        public static string LeerPrivada() { return File.ReadAllText(LlavePrivada, Encoding.UTF8).Trim(); }

        public static string PublicaDe(string privadaXml)
        {
            using (RSACryptoServiceProvider rsa = Formato.Rsa(privadaXml)) return rsa.ToXmlString(false);
        }

        public static void Guardar(string privadaXml)
        {
            Directory.CreateDirectory(Carpeta);
            Directory.CreateDirectory(Emitidas);
            File.WriteAllText(LlavePrivada, privadaXml, new UTF8Encoding(false));
            File.WriteAllText(LlavePublica, PublicaDe(privadaXml), new UTF8Encoding(false));
        }

        public static string CrearLlaves()
        {
            CspParameters p = new CspParameters(24);
            p.Flags = CspProviderFlags.CreateEphemeralKey;
            using (RSACryptoServiceProvider rsa = new RSACryptoServiceProvider(3072, p))
            {
                rsa.PersistKeyInCsp = false;
                string xml = rsa.ToXmlString(true);
                Guardar(xml);
                return xml;
            }
        }

        public static void Anotar(DatosLicencia d, string archivo)
        {
            Directory.CreateDirectory(Carpeta);
            bool nuevo = !File.Exists(Historial);
            using (StreamWriter w = new StreamWriter(Historial, true, new UTF8Encoding(true)))
            {
                if (nuevo) w.WriteLine("emitida_utc;institucion;correo;vence_utc;id;archivo");
                w.WriteLine(string.Join(";", new string[] {
                    Formato.FechaIso(d.EmitidaUtc), Csv(d.Institucion), Csv(d.Correo),
                    d.VenceUtc.HasValue ? Formato.FechaIso(d.VenceUtc.Value) : "sin-vencimiento", d.Id, Csv(archivo) }));
            }
        }

        static string Csv(string s) { return (s ?? "").Replace(";", ",").Replace("\"", "'"); }

        public static List<string[]> LeerHistorial()
        {
            List<string[]> filas = new List<string[]>();
            if (!File.Exists(Historial)) return filas;
            string[] lineas = File.ReadAllLines(Historial, Encoding.UTF8);
            for (int i = 1; i < lineas.Length; i++)
            {
                string[] c = lineas[i].Split(';');
                if (c.Length >= 5) filas.Add(c);
            }
            filas.Reverse();
            return filas;
        }
    }

    // ------------------------------------------------------------------------------------
    // Interfaz
    // ------------------------------------------------------------------------------------
    static class Estilo
    {
        public static readonly Color Azul = Color.FromArgb(0x00, 0x33, 0x66);
        public static readonly Color AzulOscuro = Color.FromArgb(0x00, 0x26, 0x4D);
        public static readonly Color AzulClaro = Color.FromArgb(0xE6, 0xED, 0xF5);
        public static readonly Color Rojo = Color.FromArgb(0xE2, 0x10, 0x10);
        public static readonly Color Fondo = Color.FromArgb(0xF3, 0xF5, 0xF8);
        public static readonly Color Borde = Color.FromArgb(0xDD, 0xE4, 0xEC);
        public static readonly Color Texto = Color.FromArgb(0x15, 0x20, 0x2B);
        public static readonly Color TextoSuave = Color.FromArgb(0x53, 0x64, 0x71);
        public static readonly Color Verde = Color.FromArgb(0x1B, 0x7F, 0x4B);

        public static Font Fuente(float tam, FontStyle st) { return new Font("Segoe UI", tam, st); }
        public static Font Fuente(float tam) { return Fuente(tam, FontStyle.Regular); }

        public static Button Boton(string texto, bool primario)
        {
            Button b = new Button();
            b.Text = texto;
            b.FlatStyle = FlatStyle.Flat;
            b.Cursor = Cursors.Hand;
            b.Font = Fuente(10f, FontStyle.Bold);
            b.Height = 38;
            b.AutoSize = false;
            b.Padding = new Padding(14, 0, 14, 0);
            if (primario)
            {
                b.BackColor = Azul;
                b.ForeColor = Color.White;
                b.FlatAppearance.BorderSize = 0;
                b.FlatAppearance.MouseOverBackColor = AzulOscuro;
            }
            else
            {
                b.BackColor = Color.White;
                b.ForeColor = Azul;
                b.FlatAppearance.BorderColor = Azul;
                b.FlatAppearance.BorderSize = 1;
                b.FlatAppearance.MouseOverBackColor = AzulClaro;
            }
            return b;
        }

        public static Button Chip(string texto)
        {
            Button b = Boton(texto, false);
            b.Font = Fuente(9f);
            b.Height = 30;
            b.Padding = new Padding(6, 0, 6, 0);
            b.FlatAppearance.BorderColor = Borde;
            return b;
        }

        public static Label Etiqueta(string texto)
        {
            Label l = new Label();
            l.Text = texto;
            l.AutoSize = true;
            l.Font = Fuente(9f, FontStyle.Bold);
            l.ForeColor = TextoSuave;
            l.Margin = new Padding(0, 10, 0, 4);
            return l;
        }
    }

    /// Panel blanco con borde redondeado (tarjeta).
    class Tarjeta : Panel
    {
        public Tarjeta()
        {
            BackColor = Color.White;
            Padding = new Padding(22, 18, 22, 18);
            DoubleBuffered = true;
        }

        protected override void OnPaint(PaintEventArgs e)
        {
            base.OnPaint(e);
            e.Graphics.SmoothingMode = SmoothingMode.AntiAlias;
            Rectangle r = new Rectangle(0, 0, Width - 1, Height - 1);
            using (GraphicsPath gp = Redondeado(r, 14))
            using (Pen p = new Pen(Estilo.Borde))
            {
                e.Graphics.DrawPath(p, gp);
            }
        }

        protected override void OnResize(EventArgs e)
        {
            base.OnResize(e);
            using (GraphicsPath gp = Redondeado(new Rectangle(0, 0, Width, Height), 14)) Region = new Region(gp);
            Invalidate();
        }

        static GraphicsPath Redondeado(Rectangle r, int radio)
        {
            int d = radio * 2;
            GraphicsPath gp = new GraphicsPath();
            gp.AddArc(r.X, r.Y, d, d, 180, 90);
            gp.AddArc(r.Right - d, r.Y, d, d, 270, 90);
            gp.AddArc(r.Right - d, r.Bottom - d, d, d, 0, 90);
            gp.AddArc(r.X, r.Bottom - d, d, d, 90, 90);
            gp.CloseFigure();
            return gp;
        }
    }

    class Encabezado : Panel
    {
        public string Titulo = "Navegador Seguro FMUES";
        public string Subtitulo = "Generador de licencias  ·  uso exclusivo del administrador";

        public Encabezado()
        {
            Dock = DockStyle.Top;
            Height = 92;
            DoubleBuffered = true;
        }

        protected override void OnPaint(PaintEventArgs e)
        {
            Graphics g = e.Graphics;
            g.TextRenderingHint = System.Drawing.Text.TextRenderingHint.ClearTypeGridFit;
            using (LinearGradientBrush b = new LinearGradientBrush(ClientRectangle, Estilo.Azul, Estilo.AzulOscuro, LinearGradientMode.Horizontal))
                g.FillRectangle(b, ClientRectangle);
            using (SolidBrush rojo = new SolidBrush(Estilo.Rojo))
                g.FillRectangle(rojo, 0, Height - 4, Width, 4);
            // Insignia "llave"
            Rectangle ins = new Rectangle(26, 22, 44, 44);
            g.SmoothingMode = SmoothingMode.AntiAlias;
            using (SolidBrush bl = new SolidBrush(Color.FromArgb(40, 255, 255, 255))) g.FillEllipse(bl, ins);
            using (Pen p = new Pen(Color.White, 2.6f))
            {
                g.DrawEllipse(p, 36, 33, 13, 13);
                g.DrawLine(p, 49, 39, 61, 39);
                g.DrawLine(p, 57, 39, 57, 45);
                g.DrawLine(p, 61, 39, 61, 44);
            }
            using (Font f1 = Estilo.Fuente(17f, FontStyle.Bold))
            using (Font f2 = Estilo.Fuente(9.5f))
            using (SolidBrush blanco = new SolidBrush(Color.White))
            using (SolidBrush suave = new SolidBrush(Color.FromArgb(0xC9, 0xD6, 0xE3)))
            {
                g.DrawString(Titulo, f1, blanco, 84, 20);
                g.DrawString(Subtitulo, f2, suave, 86, 52);
            }
        }
    }

    public sealed class Ventana : Form
    {
        string llavePrivada;
        string llavePublica;
        TextBox txtInstitucion, txtCorreo;
        DateTimePicker fecha;
        CheckBox sinVence;
        Label lblResumen, lblEstado, lblHuella;
        Button btnGenerar, btnCopiarCodigo;
        ListView lista;
        string ultimoTexto;

        public Ventana()
        {
            Text = "Generador de licencias · Navegador Seguro FMUES";
            Font = Estilo.Fuente(10f);
            BackColor = Estilo.Fondo;
            ForeColor = Estilo.Texto;
            StartPosition = FormStartPosition.CenterScreen;
            AutoScaleDimensions = new SizeF(96F, 96F);
            AutoScaleMode = AutoScaleMode.Dpi;
            ClientSize = new Size(860, 720);
            MinimumSize = new Size(820, 680);
            try { Icon = Icon.ExtractAssociatedIcon(Application.ExecutablePath); } catch { }

            Controls.Add(Cuerpo());
            Controls.Add(PiePagina());
            Controls.Add(new Encabezado());
            Shown += delegate { Iniciar(); };
        }

        Control Cuerpo()
        {
            TableLayoutPanel t = new TableLayoutPanel();
            t.Dock = DockStyle.Fill;
            t.Padding = new Padding(22, 18, 22, 8);
            t.ColumnCount = 1;
            t.RowCount = 2;
            t.RowStyles.Add(new RowStyle(SizeType.AutoSize));
            t.RowStyles.Add(new RowStyle(SizeType.Percent, 100f));
            t.Controls.Add(TarjetaNueva(), 0, 0);
            t.Controls.Add(TarjetaHistorial(), 0, 1);
            return t;
        }

        Control TarjetaNueva()
        {
            Tarjeta c = new Tarjeta();
            c.Dock = DockStyle.Top;
            c.Margin = new Padding(0, 0, 0, 14);
            c.AutoSize = true;
            c.AutoSizeMode = AutoSizeMode.GrowAndShrink;

            FlowLayoutPanel f = new FlowLayoutPanel();
            f.FlowDirection = FlowDirection.TopDown;
            f.WrapContents = false;
            f.AutoSize = true;
            f.Dock = DockStyle.Fill;
            f.BackColor = Color.White;

            Label titulo = new Label();
            titulo.Text = "Nueva licencia";
            titulo.Font = Estilo.Fuente(14f, FontStyle.Bold);
            titulo.ForeColor = Estilo.Azul;
            titulo.AutoSize = true;
            f.Controls.Add(titulo);
            Label sub = new Label();
            sub.Text = "Una licencia por institución. El archivo .safelicense se carga en cada teléfono.";
            sub.ForeColor = Estilo.TextoSuave;
            sub.AutoSize = true;
            sub.Margin = new Padding(0, 2, 0, 6);
            f.Controls.Add(sub);

            TableLayoutPanel campos = new TableLayoutPanel();
            campos.ColumnCount = 2;
            campos.AutoSize = true;
            campos.ColumnStyles.Add(new ColumnStyle(SizeType.Absolute, 380));
            campos.ColumnStyles.Add(new ColumnStyle(SizeType.Absolute, 380));

            campos.Controls.Add(Estilo.Etiqueta("INSTITUCIÓN"), 0, 0);
            campos.Controls.Add(Estilo.Etiqueta("CORREO DEL RESPONSABLE"), 1, 0);
            txtInstitucion = Caja("Ej.: Facultad de Medicina UES");
            txtCorreo = Caja("correo@institucion.edu.sv");
            campos.Controls.Add(txtInstitucion, 0, 1);
            campos.Controls.Add(txtCorreo, 1, 1);
            f.Controls.Add(campos);

            f.Controls.Add(Estilo.Etiqueta("VIGENCIA"));
            FlowLayoutPanel vig = new FlowLayoutPanel();
            vig.AutoSize = true;
            vig.WrapContents = false;
            vig.BackColor = Color.White;
            fecha = new DateTimePicker();
            fecha.Format = DateTimePickerFormat.Long;
            fecha.Width = 260;
            fecha.MinDate = DateTime.Today;
            fecha.Value = DateTime.Today.AddYears(1);
            fecha.Margin = new Padding(0, 4, 12, 0);
            fecha.ValueChanged += delegate { ActualizarResumen(); };
            vig.Controls.Add(fecha);
            vig.Controls.Add(ChipPlazo("6 meses", 6));
            vig.Controls.Add(ChipPlazo("1 año", 12));
            vig.Controls.Add(ChipPlazo("2 años", 24));
            sinVence = new CheckBox();
            sinVence.Text = "Sin vencimiento";
            sinVence.AutoSize = true;
            sinVence.Margin = new Padding(14, 8, 0, 0);
            sinVence.CheckedChanged += delegate { fecha.Enabled = !sinVence.Checked; ActualizarResumen(); };
            vig.Controls.Add(sinVence);
            f.Controls.Add(vig);

            lblResumen = new Label();
            lblResumen.AutoSize = true;
            lblResumen.ForeColor = Estilo.TextoSuave;
            lblResumen.Margin = new Padding(0, 10, 0, 6);
            f.Controls.Add(lblResumen);

            FlowLayoutPanel botones = new FlowLayoutPanel();
            botones.AutoSize = true;
            botones.WrapContents = false;
            botones.BackColor = Color.White;
            botones.Margin = new Padding(0, 6, 0, 0);
            btnGenerar = Estilo.Boton("Generar licencia", true);
            btnGenerar.Width = 190;
            btnGenerar.Click += delegate { Generar(); };
            btnCopiarCodigo = Estilo.Boton("Copiar código", false);
            btnCopiarCodigo.Width = 150;
            btnCopiarCodigo.Enabled = false;
            btnCopiarCodigo.Margin = new Padding(10, 3, 3, 3);
            btnCopiarCodigo.Click += delegate
            {
                if (ultimoTexto != null) { Clipboard.SetText(ultimoTexto); Estado("Código copiado. Puedes pegarlo en un correo o chat.", Estilo.Verde); }
            };
            Button verificar = Estilo.Boton("Verificar archivo…", false);
            verificar.Width = 170;
            verificar.Margin = new Padding(10, 3, 3, 3);
            verificar.Click += delegate { VerificarArchivo(); };
            botones.Controls.Add(btnGenerar);
            botones.Controls.Add(btnCopiarCodigo);
            botones.Controls.Add(verificar);
            f.Controls.Add(botones);

            c.Controls.Add(f);
            return c;
        }

        Button ChipPlazo(string texto, int meses)
        {
            Button b = Estilo.Chip(texto);
            b.Width = 84;
            b.Margin = new Padding(0, 3, 8, 0);
            b.Click += delegate { sinVence.Checked = false; fecha.Value = DateTime.Today.AddMonths(meses); };
            return b;
        }

        TextBox Caja(string ejemplo)
        {
            TextBox t = new TextBox();
            t.Width = 360;
            t.Font = Estilo.Fuente(11f);
            t.BorderStyle = BorderStyle.FixedSingle;
            t.Margin = new Padding(0, 0, 16, 0);
            SetCue(t, ejemplo);
            t.TextChanged += delegate { ActualizarResumen(); };
            return t;
        }

        Control TarjetaHistorial()
        {
            Tarjeta c = new Tarjeta();
            c.Dock = DockStyle.Fill;
            c.Margin = new Padding(0);

            Label titulo = new Label();
            titulo.Text = "Licencias emitidas";
            titulo.Font = Estilo.Fuente(12f, FontStyle.Bold);
            titulo.ForeColor = Estilo.Azul;
            titulo.Dock = DockStyle.Top;
            titulo.Height = 30;

            lista = new ListView();
            lista.View = View.Details;
            lista.FullRowSelect = true;
            lista.BorderStyle = BorderStyle.None;
            lista.Dock = DockStyle.Fill;
            lista.HeaderStyle = ColumnHeaderStyle.Nonclickable;
            lista.Columns.Add("Emitida", 120);
            lista.Columns.Add("Institución", 230);
            lista.Columns.Add("Correo", 210);
            lista.Columns.Add("Vence", 120);
            lista.Columns.Add("ID", 90);
            lista.DoubleClick += delegate { AbrirCarpeta(); };

            Label ayuda = new Label();
            ayuda.Text = "Doble clic: abrir la carpeta de licencias. Para renovar, emite una licencia nueva con otra fecha.";
            ayuda.ForeColor = Estilo.TextoSuave;
            ayuda.Font = Estilo.Fuente(8.5f);
            ayuda.Dock = DockStyle.Bottom;
            ayuda.Height = 22;
            ayuda.TextAlign = ContentAlignment.BottomLeft;

            c.Controls.Add(lista);
            c.Controls.Add(ayuda);
            c.Controls.Add(titulo);
            return c;
        }

        Control PiePagina()
        {
            Panel p = new Panel();
            p.Dock = DockStyle.Bottom;
            p.Height = 46;
            p.BackColor = Color.White;
            p.Padding = new Padding(22, 6, 22, 6);
            p.Paint += delegate(object s, PaintEventArgs e) { using (Pen pen = new Pen(Estilo.Borde)) e.Graphics.DrawLine(pen, 0, 0, p.Width, 0); };

            lblEstado = new Label();
            lblEstado.Dock = DockStyle.Fill;
            lblEstado.TextAlign = ContentAlignment.MiddleLeft;
            lblEstado.ForeColor = Estilo.TextoSuave;

            FlowLayoutPanel der = new FlowLayoutPanel();
            der.Dock = DockStyle.Right;
            der.AutoSize = true;
            der.WrapContents = false;
            lblHuella = new Label();
            lblHuella.AutoSize = true;
            lblHuella.ForeColor = Estilo.TextoSuave;
            lblHuella.Font = Estilo.Fuente(9f);
            lblHuella.Margin = new Padding(0, 9, 10, 0);
            Button copiar = Estilo.Chip("Copiar llave pública");
            copiar.Width = 160;
            copiar.Click += delegate
            {
                if (llavePublica != null)
                {
                    Clipboard.SetText(llavePublica);
                    Estado("Llave pública copiada. Es la que se pone dentro de la app (se puede compartir).", Estilo.Verde);
                }
            };
            Button carpeta = Estilo.Chip("Abrir carpeta");
            carpeta.Width = 110;
            carpeta.Margin = new Padding(8, 3, 0, 0);
            carpeta.Click += delegate { AbrirCarpeta(); };
            der.Controls.Add(lblHuella);
            der.Controls.Add(copiar);
            der.Controls.Add(carpeta);

            p.Controls.Add(lblEstado);
            p.Controls.Add(der);
            return p;
        }

        // ---------------------------------------------------------------- lógica

        public static bool ModoPrueba;

        void Iniciar()
        {
            if (!Almacen.HayLlaves())
            {
                if (ModoPrueba) Almacen.CrearLlaves();
                else if (!PrimeraVez()) { Close(); return; }
            }
            try
            {
                llavePrivada = Almacen.LeerPrivada();
                llavePublica = Almacen.PublicaDe(llavePrivada);
            }
            catch (Exception ex)
            {
                MessageBox.Show(this, "No se pudo leer la llave privada:\n" + Almacen.LlavePrivada + "\n\n" + ex.Message,
                    "Llave dañada", MessageBoxButtons.OK, MessageBoxIcon.Error);
                Close();
                return;
            }
            lblHuella.Text = "Llave " + Formato.Huella(llavePublica);
            CargarHistorial();
            ActualizarResumen();
            Estado("Listo. Llaves en " + Almacen.Carpeta, Estilo.TextoSuave);
            txtInstitucion.Focus();
        }

        bool PrimeraVez()
        {
            DialogResult r = MessageBox.Show(this,
                "Todavía no hay llaves de licencia en esta PC.\n\n" +
                "Sí: crear llaves NUEVAS (la primera vez).\n" +
                "No: importar una llave privada que ya tienes (copia de seguridad).\n\n" +
                "La llave privada se guarda solo en:\n" + Almacen.Carpeta,
                "Configurar llaves", MessageBoxButtons.YesNoCancel, MessageBoxIcon.Question);
            if (r == DialogResult.Yes)
            {
                Cursor = Cursors.WaitCursor;
                try { Almacen.CrearLlaves(); }
                finally { Cursor = Cursors.Default; }
                MessageBox.Show(this,
                    "Llaves creadas.\n\n" +
                    "1) Haz copia de seguridad de la carpeta NavegadorSeguro-licencias (USB, nube). " +
                    "Si se pierde la llave privada, las licencias nuevas no funcionarán con la app.\n\n" +
                    "2) Pulsa \"Copiar llave pública\" (abajo) y envíala para ponerla dentro de la app. " +
                    "La llave pública se puede compartir; la privada NO.",
                    "Llaves creadas", MessageBoxButtons.OK, MessageBoxIcon.Information);
                return true;
            }
            if (r == DialogResult.No)
            {
                OpenFileDialog d = new OpenFileDialog();
                d.Title = "Selecciona llave-privada.xml";
                d.Filter = "Llave privada (*.xml)|*.xml";
                if (d.ShowDialog(this) != DialogResult.OK) return false;
                try
                {
                    string xml = File.ReadAllText(d.FileName, Encoding.UTF8).Trim();
                    if (!xml.Contains("<D>")) throw new InvalidDataException("El archivo no contiene una llave privada.");
                    Almacen.Guardar(xml);
                    return true;
                }
                catch (Exception ex)
                {
                    MessageBox.Show(this, ex.Message, "No se pudo importar", MessageBoxButtons.OK, MessageBoxIcon.Error);
                    return false;
                }
            }
            return false;
        }

        DateTime? VenceUtc()
        {
            if (sinVence.Checked) return null;
            // Válida hasta el final del día elegido (hora de esta PC).
            return DateTime.SpecifyKind(fecha.Value.Date.AddDays(1).AddSeconds(-1), DateTimeKind.Local).ToUniversalTime();
        }

        void ActualizarResumen()
        {
            if (lblResumen == null || fecha == null) return;
            string inst = Formato.Limpiar(txtInstitucion.Text);
            string vig = sinVence.Checked ? "sin vencimiento"
                : "hasta el " + fecha.Value.ToString("dddd d 'de' MMMM 'de' yyyy", new CultureInfo("es-ES")) +
                  " (" + Math.Max(0, (fecha.Value.Date - DateTime.Today).Days) + " días)";
            lblResumen.Text = (inst.Length > 0 ? inst : "La institución") + " podrá usar la app " + vig + ".";
        }

        void Generar()
        {
            string inst = Formato.Limpiar(txtInstitucion.Text);
            string correo = Formato.Limpiar(txtCorreo.Text).ToLowerInvariant();
            if (inst.Length < 3) { Aviso("Escribe el nombre de la institución."); txtInstitucion.Focus(); return; }
            try
            {
                MailAddress m = new MailAddress(correo);
                if (m.Address != correo || !correo.Contains(".")) throw new FormatException();
            }
            catch (FormatException) { Aviso("Escribe un correo válido."); txtCorreo.Focus(); return; }

            DatosLicencia d = new DatosLicencia();
            d.Institucion = inst;
            d.Correo = correo;
            d.EmitidaUtc = DateTime.UtcNow;
            d.VenceUtc = VenceUtc();
            d.Id = Guid.NewGuid().ToString();

            string texto;
            try { texto = Formato.Firmar(d, llavePrivada); }
            catch (Exception ex) { Aviso("No se pudo firmar la licencia: " + ex.Message); return; }

            Directory.CreateDirectory(Almacen.Emitidas);
            SaveFileDialog s = new SaveFileDialog();
            s.Title = "Guardar licencia";
            s.Filter = "Licencia del Navegador Seguro (*.safelicense)|*.safelicense";
            s.InitialDirectory = Almacen.Emitidas;
            s.FileName = "licencia-" + Slug(inst) + "-" + DateTime.Now.ToString("yyyyMMdd", CultureInfo.InvariantCulture) + ".safelicense";
            if (s.ShowDialog(this) != DialogResult.OK) return;

            File.WriteAllText(s.FileName, texto, new UTF8Encoding(false));
            Almacen.Anotar(d, Path.GetFileName(s.FileName));
            ultimoTexto = texto;
            btnCopiarCodigo.Enabled = true;
            CargarHistorial();
            Estado("✓ Licencia creada: " + Path.GetFileName(s.FileName) + ". Envía ese archivo a la institución.", Estilo.Verde);
        }

        void VerificarArchivo()
        {
            OpenFileDialog o = new OpenFileDialog();
            o.Title = "Verificar licencia";
            o.Filter = "Licencia (*.safelicense)|*.safelicense|Todos los archivos (*.*)|*.*";
            if (Directory.Exists(Almacen.Emitidas)) o.InitialDirectory = Almacen.Emitidas;
            if (o.ShowDialog(this) != DialogResult.OK) return;
            string error;
            DatosLicencia d = Formato.Verificar(File.ReadAllText(o.FileName, Encoding.UTF8), llavePublica, out error);
            if (d == null)
            {
                MessageBox.Show(this, error, "Licencia no válida", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }
            bool vencida = d.VenceUtc.HasValue && DateTime.UtcNow > d.VenceUtc.Value;
            MessageBox.Show(this,
                "Institución: " + d.Institucion + "\nCorreo: " + d.Correo +
                "\nEmitida: " + d.EmitidaUtc.ToLocalTime().ToString("d 'de' MMMM 'de' yyyy HH:mm", new CultureInfo("es-ES")) +
                "\nVence: " + (d.VenceUtc.HasValue ? d.VenceUtc.Value.ToLocalTime().ToString("d 'de' MMMM 'de' yyyy", new CultureInfo("es-ES")) : "sin vencimiento") +
                "\nID: " + d.Id + "\n\n" + (vencida ? "⚠ La licencia está VENCIDA." : "✓ Licencia auténtica y vigente."),
                "Verificación", MessageBoxButtons.OK, vencida ? MessageBoxIcon.Warning : MessageBoxIcon.Information);
        }

        void CargarHistorial()
        {
            lista.BeginUpdate();
            lista.Items.Clear();
            foreach (string[] c in Almacen.LeerHistorial())
            {
                ListViewItem it = new ListViewItem(Fecha(c[0]));
                it.SubItems.Add(c[1]);
                it.SubItems.Add(c[2]);
                bool vencida = false;
                string vence = c[3] == "sin-vencimiento" ? "Sin vencimiento" : Fecha(c[3], out vencida);
                it.SubItems.Add(vence);
                it.SubItems.Add(c[4].Length > 8 ? c[4].Substring(0, 8) : c[4]);
                if (vencida) it.ForeColor = Estilo.TextoSuave;
                lista.Items.Add(it);
            }
            lista.EndUpdate();
        }

        static string Fecha(string iso)
        {
            bool v;
            return Fecha(iso, out v);
        }

        static string Fecha(string iso, out bool pasada)
        {
            pasada = false;
            DateTime d;
            if (DateTime.TryParseExact(iso, "yyyy-MM-dd'T'HH:mm:ss'Z'", CultureInfo.InvariantCulture,
                DateTimeStyles.AdjustToUniversal | DateTimeStyles.AssumeUniversal, out d))
            {
                pasada = DateTime.UtcNow > d;
                return d.ToLocalTime().ToString("dd/MM/yyyy", CultureInfo.InvariantCulture);
            }
            return iso;
        }

        void AbrirCarpeta()
        {
            Directory.CreateDirectory(Almacen.Emitidas);
            System.Diagnostics.Process.Start("explorer.exe", "\"" + Almacen.Emitidas + "\"");
        }

        void Estado(string texto, Color color)
        {
            lblEstado.Text = texto;
            lblEstado.ForeColor = color;
        }

        void Aviso(string texto)
        {
            Estado(texto, Estilo.Rojo);
            System.Media.SystemSounds.Exclamation.Play();
        }

        static string Slug(string s)
        {
            string n = s.Normalize(NormalizationForm.FormD);
            StringBuilder sb = new StringBuilder();
            foreach (char ch in n)
            {
                if (CharUnicodeInfo.GetUnicodeCategory(ch) == UnicodeCategory.NonSpacingMark) continue;
                sb.Append(char.IsLetterOrDigit(ch) ? char.ToLowerInvariant(ch) : '-');
            }
            string r = Regex.Replace(sb.ToString(), "-+", "-").Trim('-');
            return r.Length > 40 ? r.Substring(0, 40) : r;
        }

        [DllImport("user32.dll", CharSet = CharSet.Unicode)]
        static extern IntPtr SendMessage(IntPtr hWnd, int msg, IntPtr wp, string lp);

        static void SetCue(TextBox t, string texto)
        {
            t.HandleCreated += delegate { SendMessage(t.Handle, 0x1501, (IntPtr)1, texto); };
        }
    }

    static class Programa
    {
        [DllImport("user32.dll")]
        static extern bool SetProcessDPIAware();

        [STAThread]
        static int Main(string[] args)
        {
            // Modo de prueba sin interfaz (lo usa GitHub Actions para comprobar que la app
            // Android acepta las firmas hechas en Windows).
            if (args.Length == 2 && args[0] == "--autoprueba") return AutoPrueba(args[1]);

            Application.SetUnhandledExceptionMode(UnhandledExceptionMode.CatchException);
            Application.ThreadException += delegate(object s, System.Threading.ThreadExceptionEventArgs e) { MostrarError(e.Exception); };
            AppDomain.CurrentDomain.UnhandledException += delegate(object s, UnhandledExceptionEventArgs e) { MostrarError(e.ExceptionObject as Exception); };
            try { SetProcessDPIAware(); } catch { }
            Application.EnableVisualStyles();
            Application.SetCompatibleTextRenderingDefault(false);

            if (args.Length == 2 && args[0] == "--prueba-ventana")
            {
                // Abre la ventana real, la deja 4 segundos y la cierra (lo usa GitHub Actions).
                Directory.CreateDirectory(args[1]);
                string res = Path.Combine(args[1], "ventana.txt");
                try
                {
                    Ventana.ModoPrueba = true;
                    Ventana v = new Ventana();
                    Timer t = new Timer();
                    t.Interval = 4000;
                    t.Tick += delegate { t.Stop(); v.Close(); };
                    v.Shown += delegate { t.Start(); };
                    Application.Run(v);
                    File.WriteAllText(res, "OK ventana abierta y cerrada");
                    return 0;
                }
                catch (Exception ex)
                {
                    File.WriteAllText(res, "ERROR " + ex);
                    return 1;
                }
            }

            try
            {
                Application.Run(new Ventana());
            }
            catch (Exception ex)
            {
                MostrarError(ex);
                return 1;
            }
            return 0;
        }

        static void MostrarError(Exception ex)
        {
            string archivo = Path.Combine(Path.GetTempPath(), "GeneradorLicencias-error.txt");
            try { File.WriteAllText(archivo, DateTime.Now + "\r\n" + ex); } catch { }
            if (Ventana.ModoPrueba) Environment.Exit(1);
            MessageBox.Show(
                "El generador encontró un error y no pudo continuar.\n\n" +
                (ex != null ? ex.GetType().Name + ": " + ex.Message : "Error desconocido") +
                "\n\nDetalle guardado en:\n" + archivo,
                "Generador de licencias", MessageBoxButtons.OK, MessageBoxIcon.Error);
        }

        static int AutoPrueba(string carpeta)
        {
            try
            {
                Directory.CreateDirectory(carpeta);
                string priv;
                CspParameters p = new CspParameters(24);
                p.Flags = CspProviderFlags.CreateEphemeralKey;
                using (RSACryptoServiceProvider rsa = new RSACryptoServiceProvider(3072, p))
                {
                    rsa.PersistKeyInCsp = false;
                    priv = rsa.ToXmlString(true);
                }
                string pub = Almacen.PublicaDe(priv);
                File.WriteAllText(Path.Combine(carpeta, "pub.xml"), pub, new UTF8Encoding(false));

                DatosLicencia d = new DatosLicencia();
                d.Institucion = "Facultad de Medicina · Universidad de El Salvador";
                d.Correo = "evaluaciones@ues.edu.sv";
                d.EmitidaUtc = DateTime.UtcNow;
                d.VenceUtc = DateTime.UtcNow.AddYears(1);
                d.Id = Guid.NewGuid().ToString();
                string lic = Formato.Firmar(d, priv);
                File.WriteAllText(Path.Combine(carpeta, "ok.safelicense"), lic, new UTF8Encoding(false));

                d.VenceUtc = null;
                File.WriteAllText(Path.Combine(carpeta, "sinvence.safelicense"), Formato.Firmar(d, priv), new UTF8Encoding(false));

                string error;
                if (Formato.Verificar(lic, pub, out error) == null) throw new Exception("Verificación propia falló: " + error);
                if (Formato.Verificar(lic.Replace("evaluaciones@", "otro@"), pub, out error) != null) throw new Exception("Aceptó una licencia alterada.");
                File.WriteAllText(Path.Combine(carpeta, "resultado.txt"), "OK huella=" + Formato.Huella(pub));
                return 0;
            }
            catch (Exception ex)
            {
                File.WriteAllText(Path.Combine(carpeta, "resultado.txt"), "ERROR " + ex);
                return 1;
            }
        }
    }
}
