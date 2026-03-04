import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Benito {
    public static void main(String[] args){
        List<String> versos = List.of(
                "Ella viene por ahí y nunca llega sola",
                "Ella nunca llega sola",
                "To' los bandi-bandido' le sueltan las pistola",
                "Esta es noche lo que hay-hay-hay-hay-hay (dice)",
                "Perreo, baby",
                "Tra-tra, baby",
                "En la disco, baby",
                "Tra-tra, baby"
        );

        List<String> imagens = List.of(
                "src/images/img1.jpg",
                "src/images/img2.jpg",
                "src/images/img3.jpg",
                "src/images/img4.jpg",
                "src/images/img5.jpg",
                "src/images/img6.jpg",
                "src/images/img7.jpg",
                "src/images/img8.jpg"
        );

        for (int i = 0; i < versos.size(); i++) {

            ImageIcon icon = carregarImagem(imagens.get(i));

            JOptionPane.showMessageDialog(
                    null,
                    versos.get(i),
                    "EoO - BAD BUNNY",
                    JOptionPane.INFORMATION_MESSAGE,
                    icon
            );
        }
    }

    private static ImageIcon carregarImagem(String caminho) {

        ImageIcon original = new ImageIcon(caminho);
        Image img = original.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }
}
