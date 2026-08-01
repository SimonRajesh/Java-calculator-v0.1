import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Calculator implements ActionListener {
    JLabel displayLabel;
    JButton button1;
    JButton button2;
    JButton button3;
    JButton button4;
    JButton button5;
    JButton button6;
    JButton button7;
    JButton button8;
    JButton button9;
    JButton button0;
    JButton buttonAdd;
    JButton buttonPoint;
    JButton buttonEqualTo;
    JButton buttonSub;
    JButton buttonDiv;
    JButton buttonMul;
    String labelText;
    JButton buttonAc;
    Boolean isOperatorClicked=false;
    String oldValue;
    String newValue;
    String clickedOperator;
    float result;
    Color veryDarkGray = new Color(51,51,51);
    Color lightRed = new Color(255,51,51);
    Color lightGreen = new Color(66, 168, 66);
    Boolean proceed=true;


    public Calculator(){
        JFrame outerFrame = new JFrame("Calculator");
        outerFrame.setLayout(null);
        outerFrame.setSize(450,600);
        outerFrame.setLocation(300,200);
        outerFrame.getContentPane().setBackground(Color.GRAY);

        outerFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        displayLabel = new JLabel("0");
        displayLabel.setBounds(30,20,265,50);
        displayLabel.setFont(new Font("Arial",Font.PLAIN,24));
        displayLabel.setBackground(veryDarkGray);
        displayLabel.setOpaque(true);
        displayLabel.setHorizontalAlignment(SwingConstants.CENTER);
        displayLabel.setLocation(30,30);
        displayLabel.setForeground(Color.WHITE);
        outerFrame.add(displayLabel);
        displayLabel.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        button7 = new JButton(" 7 ");
        button7.setBounds(30,130,65,65);
        button7.setBackground(Color.LIGHT_GRAY);
        button7.setFont(new Font("Arial",Font.PLAIN,20));
        button7.addActionListener(this);
        outerFrame.add(button7);

        button8 = new JButton(" 8 ");
        button8.setBounds(130,130,65,65);
        button8.setBackground(Color.LIGHT_GRAY);
        button8.setFont(new Font("Arial",Font.PLAIN,20));
        button8.addActionListener(this);
        outerFrame.add(button8);

        button9 = new JButton(" 9 ");
        button9.setBounds(230,130,65,65);
        button9.setBackground(Color.LIGHT_GRAY);
        button9.addActionListener(this);
        button9.setFont(new Font("Arial",Font.PLAIN,20));
        outerFrame.add(button9);

        button4 = new JButton(" 4 ");
        button4.setBounds(30,230,65,65);
        button4.setBackground(Color.LIGHT_GRAY);
        button4.setFont(new Font("Arial",Font.PLAIN,20));
        button4.addActionListener(this);
        outerFrame.add(button4);

        button5 = new JButton(" 5 ");
        button5.setBounds(130,230,65,65);
        button5.setBackground(Color.LIGHT_GRAY);
        button5.setFont(new Font("Arial",Font.PLAIN,20));
        button5.addActionListener(this);
        outerFrame.add(button5);

        button6 = new JButton(" 6 ");
        button6.setBounds(230,230,65,65);
        button6.setBackground(Color.LIGHT_GRAY);
        button6.setFont(new Font("Arial",Font.PLAIN,20));
        button6.addActionListener(this);
        outerFrame.add(button6);

        button1 = new JButton(" 1 ");
        button1.setBounds(30,330,65,65);
        button1.setBackground(Color.LIGHT_GRAY);
        button1.setFont(new Font("Arial",Font.PLAIN,20));
        button1.addActionListener(this);
        outerFrame.add(button1);

        button2 = new JButton(" 2 ");
        button2.setBounds(130,330,65,65);
        button2.setBackground(Color.LIGHT_GRAY);
        button2.setFont(new Font("Arial",Font.PLAIN,20));
        button2.addActionListener(this);
        outerFrame.add(button2);

        button3 = new JButton(" 3 ");
        button3.setBounds(230,330,65,65);
        button3.setBackground(Color.LIGHT_GRAY);
        button3.setFont(new Font("Arial",Font.PLAIN,20));
        button3.addActionListener(this);
        outerFrame.add(button3);

        buttonPoint = new JButton(".");
        buttonPoint.setBounds(30,430,65,65);
        buttonPoint.setBackground(Color.LIGHT_GRAY);
        buttonPoint.setFont(new Font("Arial",Font.PLAIN,20));
        buttonPoint.addActionListener(this);
        outerFrame.add(buttonPoint);

        button0 = new JButton(" 0 ");
        button0.setBounds(130,430,65,65);
        button0.setBackground(Color.LIGHT_GRAY);
        button0.setFont(new Font("Arial",Font.PLAIN,20));
        button0.addActionListener(this);
        outerFrame.add(button0);

        buttonEqualTo = new JButton(" = ");
        buttonEqualTo.setBounds(230,430,65,65);
        buttonEqualTo.setBackground(lightGreen);
        buttonEqualTo.setFont(new Font("Arial",Font.PLAIN,20));
        buttonEqualTo.addActionListener(this);
        outerFrame.add(buttonEqualTo);

        buttonDiv = new JButton(" / ");
        buttonDiv.setBounds(330,130,65,65);
        buttonDiv.setBackground(Color.DARK_GRAY);
        buttonDiv.setFont(new Font("Arial",Font.PLAIN,20));
        buttonDiv.setForeground(Color.WHITE);
        buttonDiv.addActionListener(this);
        outerFrame.add(buttonDiv);

        buttonMul = new JButton(" X ");
        buttonMul.setBounds(330,230,65,65);
        buttonMul.setBackground(Color.DARK_GRAY);
        buttonMul.setFont(new Font("Arial",Font.PLAIN,20));
        buttonMul.setForeground(Color.WHITE);
        buttonMul.addActionListener(this);
        outerFrame.add(buttonMul);

        buttonAdd = new JButton(" + ");
        buttonAdd.setBounds(330,330,65,65);
        buttonAdd.setBackground(Color.DARK_GRAY);
        buttonAdd.setFont(new Font("Arial",Font.PLAIN,20));
        buttonAdd.setForeground(Color.WHITE);
        buttonAdd.addActionListener(this);
        outerFrame.add(buttonAdd);

        buttonSub = new JButton(" - ");
        buttonSub.setBounds(330,430,65,65);
        buttonSub.setBackground(Color.DARK_GRAY);
        buttonSub.setFont(new Font("Arial",Font.PLAIN,20));
        buttonSub.setForeground(Color.WHITE);
        buttonSub.addActionListener(this);
        outerFrame.add(buttonSub);

        buttonAc = new JButton(" AC ");
        buttonAc.setBounds(330,30,65,50);
        buttonAc.setBackground(lightRed);
        buttonAc.setFont(new Font("Arial",Font.BOLD,16));
        buttonAc.setForeground(Color.WHITE);
        buttonAc.addActionListener(this);
        outerFrame.add(buttonAc);
        outerFrame.setVisible(true);



    }
    static void main(String[] args)
    {
        new Calculator();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==button7)
        {
            labelText = displayLabel.getText();
            if(isOperatorClicked || labelText.equals("0"))
                displayLabel.setText("7");
            else
                displayLabel.setText(labelText + "7");
            isOperatorClicked = false;
        }
        else if(e.getSource()==button8)
        {
            labelText = displayLabel.getText();
            if(isOperatorClicked || labelText.equals("0"))
                displayLabel.setText("8");
            else
                displayLabel.setText(labelText + "8");
            isOperatorClicked = false;
        }
        else if(e.getSource()==button9)
        {
            labelText = displayLabel.getText();
            if(isOperatorClicked || labelText.equals("0"))
                displayLabel.setText("9");
            else
                displayLabel.setText(labelText + "9");
            isOperatorClicked = false;
        }
        else if(e.getSource()==button4)
        {
            labelText = displayLabel.getText();
            if(isOperatorClicked || labelText.equals("0"))
                displayLabel.setText("4");
            else
                displayLabel.setText(labelText + "4");
            isOperatorClicked = false;
        }
        else if(e.getSource()==button5)
        {
            labelText = displayLabel.getText();
            if(isOperatorClicked || labelText.equals("0"))
                displayLabel.setText("5");
            else
                displayLabel.setText(labelText + "5");
            isOperatorClicked = false;
        }
        else if(e.getSource()==button6)
        {
            labelText = displayLabel.getText();
            if(isOperatorClicked || labelText.equals("0"))
                displayLabel.setText("6");
            else
                displayLabel.setText(labelText + "6");
            isOperatorClicked = false;
        }
        else if(e.getSource()==button1)
        {
            labelText = displayLabel.getText();
            if(isOperatorClicked || labelText.equals("0"))
                displayLabel.setText("1");
            else
                displayLabel.setText(labelText + "1");
            isOperatorClicked = false;
        }
        else if(e.getSource()==button2)
        {
            labelText = displayLabel.getText();
            if(isOperatorClicked || labelText.equals("0"))
                displayLabel.setText("2");
            else
                displayLabel.setText(labelText + "2");
            isOperatorClicked = false;
        }
        else if(e.getSource()==button3)
        {
            labelText = displayLabel.getText();
            if(isOperatorClicked || labelText.equals("0"))
                displayLabel.setText("3");
            else
                displayLabel.setText(labelText + "3");
            isOperatorClicked = false;
        }
        else if(e.getSource()==buttonPoint)
        {
            labelText=displayLabel.getText();
            if(isOperatorClicked)
                displayLabel.setText("0.");
            else
                displayLabel.setText(labelText+".");
            isOperatorClicked=false;
        }
        else if(e.getSource()==button0)
        {
            labelText = displayLabel.getText();
            if(isOperatorClicked || labelText.equals("0"))
                displayLabel.setText("0");
            else
                displayLabel.setText(labelText + "0");
            isOperatorClicked = false;
        }
        else if(e.getSource()==buttonEqualTo)
        {
            try {
                isOperatorClicked = true;

                newValue = displayLabel.getText();
                float oldValueF = Float.parseFloat(oldValue);
                float newValueF = Float.parseFloat(newValue);

                if (clickedOperator.equals("+")) {
                    result = oldValueF + newValueF;
                } else if (clickedOperator.equals("-")) {
                    result = oldValueF - newValueF;
                } else if (clickedOperator.equals("X")) {
                    result = oldValueF * newValueF;
                } else if (clickedOperator.equals("/")) {
                    if (newValueF == 0.0) {
                        displayLabel.setText("NaN");
                        proceed = false;
                    } else if (oldValueF == 0.0)
                        result = 0;
                    else
                        result = oldValueF / newValueF;
                }
                if (proceed == true) {
                    String resultString;
                    if(result==(int)result)
                        resultString = String.valueOf((int)result);
                    else
                        resultString = String.valueOf(result);

                    displayLabel.setText(resultString + " ");
                }
                proceed = true;
            }catch(Exception E)
            {
                displayLabel.setText("Error");
            }
        }
        else if(e.getSource()==buttonDiv)
        {
            clickedOperator="/";
            oldValue=displayLabel.getText();
            displayLabel.setText("/");
            isOperatorClicked=true;
        }
        else if(e.getSource()==buttonMul)
        {
            isOperatorClicked=true;
            clickedOperator="X";
            oldValue=displayLabel.getText();
            displayLabel.setText("X");
        }
        else if(e.getSource()==buttonAdd)
        {
            isOperatorClicked=true;
            clickedOperator="+";
            oldValue=displayLabel.getText();
            displayLabel.setText("+");
        }
        else if(e.getSource()==buttonSub)
        {
            isOperatorClicked=true;
            clickedOperator="-";
            oldValue=displayLabel.getText();
            displayLabel.setText("-");
        }
        else if(e.getSource()==buttonAc)
        {
            isOperatorClicked=true;
            displayLabel.setText("");
        }

    }
}