import java.awt.GridLayout;
import javax.swing.*;
public class StringReversalGUI
{
    public static String getInput(JTextField textfield)
    {
        return textfield.getText();
    }
    public static String reverse(String word)
    {
        String result="";
        for(int i=word.length()-1;i>=0;i--)
        {
            result=result+word.charAt(i);
        }
        return result;
    }

    public static void displayResult(JFrame frame,String result)
    {
        JOptionPane.showMessageDialog(frame, "Reversed word: "+result);
    }
    public static void main(String[] args) {
        //String result,choice,display;
        JFrame frame=new JFrame("String Reversal GUI App");
          JLabel label=new JLabel("Enter a word: ");
        JTextField textField=new JTextField(20);
        JLabel resultLabel = new JLabel("Reserved Word: ");
        JLabel countLabel=new JLabel("Character Count: 0");
        JButton reverseButton=new JButton("Reverse");
        JButton clear=new JButton("Clear");
        JPanel panel=new JPanel(new GridLayout(4,2,10,10));

        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panel.add(label);
       panel.add(textField);
       panel.add(resultLabel);
       panel.add(reverseButton);
       panel.add(countLabel);
       panel.add(clear);

       reverseButton.addActionListener(e ->
       {
        /*String word=textField.getText();
        String reversed=reverse(word);
        //JOptionPane.showMessageDialog(frame,"");
        displayResult(frame, reversed);*/

        String word=getInput(textField);//to get input and this will pass to the getinput method
        if(word.trim().isEmpty())// in case if user press reverse or any button without typing inside the text box.
        {
            JOptionPane.showMessageDialog(frame,"Please enter a word!");
        }else
        {
            String reversed=reverse(word);
           // displayResult(frame, reversed);//this code will display the output in JOptionpane message window 
           resultLabel.setText("Reserved word: "+reversed);//this will display inside the same window
           countLabel.setText("Character count: "+word.length());
        }
        
       
       
       });

       clear.addActionListener(e ->
        {
             textField.setText("");
       textField.requestFocus();
       resultLabel.setText("Reversed Word: ");
       countLabel.setText("Character Count: 0");
       });

       frame.add(panel);
        frame.setVisible(true);
    }
}