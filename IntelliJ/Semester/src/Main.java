import javax.swing.text.DefaultEditorKit;
import java.awt.*;
class Menus{
    Menus(){
        Frame f = new Frame("Menus");
        MenuBar m = new MenuBar();
        Menu sub1 = new Menu("Main Menu");
        Menu sub2 = new Menu("Menu 2");
        Menu sub3 = new Menu("Menu 3");
        MenuItem i1 = new MenuItem("first");
        MenuItem i2 = new MenuItem("second");
        MenuItem i3 = new MenuItem("third");
        MenuItem i4 = new MenuItem("fourth");
        MenuItem i5 = new MenuItem("fifth");
        MenuItem i6 = new MenuItem("sixth");

        sub1.add(i1);
        sub1.add(i2);
        sub2.add(i3);
        sub2.add(i4);
        sub3.add(i5);
        sub3.add(i6);

        sub1.add(sub2);
        sub2.add(sub3);
        m.add(sub1);

        f.setMenuBar(m);
        f.setSize(400, 400);
        f.setVisible(true);
    }

    public static void main(String args[]){
        new Menus();
    }
}