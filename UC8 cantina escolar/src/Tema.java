
import java.awt.Color;
import javax.swing.UIManager;

public class Tema {
// Cores em hexadecimal: 0x + EXATAMENTE 6 dígitos (vermelho, verde, azul)

//    private static final Color FUNDO = new Color(0xFFF3E0); // creme
//    private static final Color TEXTO = new Color(0x5D2E0C); // marrom
//    private static final Color DESTAQUE = new Color(0xE65100); // laranja
    
    private static final Color FUNDO = new Color(0xE3F2FD); // azul muito claro (gelo)
    private static final Color TEXTO = new Color(0x0D47A1); // azul marinho escuro
    private static final Color DESTAQUE = new Color(0x1976D2); // azul vibrante

    public static void aplicar() {
        UIManager.put("Panel.background", FUNDO); // fundo das telas
        UIManager.put("OptionPane.background", FUNDO); // fundo dos avisos
        UIManager.put("OptionPane.messageForeground", TEXTO); // texto dos avisos
        UIManager.put("Label.foreground", TEXTO); // texto dos rótulos
        UIManager.put("Button.background", DESTAQUE); // fundo dos botões
        UIManager.put("Button.foreground", Color.WHITE); // texto dos botões
        UIManager.put("Button.focus", new Color(0, 0, 0, 0)); // sem retângulo no foco
    }
}
