/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javagui02;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author iektm1-04
 */
public class PictureFrame extends JDialog implements ActionListener{
    JLabel jlbPicture;
    JComboBox picSelect;
    String path, prevImg;
    JButton exitButton;
    
    PictureFrame(MainFrame mf){
    super(mf, true);
    createGUI();
    }
    
    PictureFrame(MainFrame mf, String t){
    super(mf,t, true);
    createGUI();
    }
    
    private void createGUI(){
        path = System.getProperty("user.dir");
        setSize(250,300);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        
        DefaultComboBoxModel dlm = new DefaultComboBoxModel();
        dlm.addElement("Bird.gif");
        dlm.addElement("Cat.gif");
        dlm.addElement("Dog.gif");
        dlm.addElement("Pig.gif");
        dlm.addElement("Rabbit.gif");
        
        picSelect = new JComboBox(dlm);
        jlbPicture = new JLabel("");
        ImageIcon im = new ImageIcon(path+"/resources/Bird.gif");
        ImageIcon imscaled = new ImageIcon(im.getImage().getScaledInstance(250,250,Image.SCALE_SMOOTH));
        jlbPicture.setIcon(imscaled);
        prevImg = "Bird.gif";
        
        exitButton = new JButton("Exit");
        
        c.gridx = 0;
        c.gridy = 0;
        c.anchor = GridBagConstraints.PAGE_START;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        add(picSelect,c);
        
        c.gridx = 0;
        c.gridy = 1;
        c.anchor = GridBagConstraints.CENTER;
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1.0;
        c.weighty = 1.0;
        c.gridheight = 3;
        add(jlbPicture,c);
        
        c.gridx=0;
        c.gridy=4;
        c.anchor = GridBagConstraints.LINE_END;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0.0;
        c.weighty = 0.0;
        c.gridheight = 1;
        add(exitButton, c);
        
        picSelect.addActionListener(this);
        exitButton.addActionListener(this);
    }
    
    public void actionPerformed(ActionEvent e) {

    if (e.getSource() == exitButton) {
        int answer = JOptionPane.showConfirmDialog(this,"You wanna delete","Confirmation",JOptionPane.YES_NO_OPTION);
        if(answer==JOptionPane.YES_OPTION)
            this.setVisible(false);
    }
    else if (e.getSource() == picSelect) {

        String s = (String) picSelect.getSelectedItem();

        if (!s.equals(prevImg)) {

            ImageIcon im = new ImageIcon(path + "/resources/" + s);

            ImageIcon imscaled = new ImageIcon(
                im.getImage().getScaledInstance(
                    250, 250, Image.SCALE_SMOOTH
                )
            );

            jlbPicture.setIcon(imscaled);
            prevImg = s;
        }
    }
}
}