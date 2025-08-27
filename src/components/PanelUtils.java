/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package components;

import javax.swing.JPanel;

/**
 *
 * @author Admin
 */
public class PanelUtils {
    private static JPanel pnl_content;
    public static void setPanel(JPanel content){
        pnl_content = content;
    }
    public static void SwitchContent(JPanel content){
        StatusMenu.setFalseAll();
        pnl_content.removeAll();
        pnl_content.add(content);
        pnl_content.revalidate();
        pnl_content.repaint();
    }
}
