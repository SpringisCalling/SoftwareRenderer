import javax.swing.JFrame;



public class Main {

    public static void main(String[] args){

        JFrame frame = new JFrame ("WindowContext");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        while (true){

            System.out.println("Program Loop");

        }
    }
}
