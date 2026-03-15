package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public class StudentLeaveDetails extends JFrame implements ActionListener {

    Choice choiceRollNo;
    JTable table;
    JButton search, print, cancel;

    StudentLeaveDetails() {

        setLayout(null);

        // Top Panel
        JPanel panel = new JPanel();
        panel.setBackground(new Color(210,232,252));
        panel.setBounds(0,0,900,100);
        panel.setLayout(null);
        add(panel);

        JLabel heading = new JLabel("Search by Roll Number");
        heading.setBounds(20,20,200,25);
        heading.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(heading);   // ✅ FIX

        choiceRollNo = new Choice();
        choiceRollNo.setBounds(220,20,150,25);
        panel.add(choiceRollNo);

        try{
            Conn c = new Conn();
            ResultSet rs = c.statement.executeQuery("select * from student");

            while(rs.next()){
                choiceRollNo.add(rs.getString("rollno"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        search = new JButton("Search");
        search.setBounds(20,60,90,25);
        search.addActionListener(this);
        panel.add(search);

        print = new JButton("Print");
        print.setBounds(120,60,90,25);
        print.addActionListener(this);
        panel.add(print);

        cancel = new JButton("Cancel");
        cancel.setBounds(220,60,90,25);
        cancel.addActionListener(this);
        panel.add(cancel);

        // Table
        table = new JTable();

        try{
            Conn c = new Conn();
            ResultSet rs = c.statement.executeQuery("select * from studentleave");
            table.setModel(DbUtils.resultSetToTableModel(rs));

        }catch(Exception e){
            e.printStackTrace();
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0,100,900,600);
        add(jsp);

        setSize(900,700);
        setLocation(300,100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource()==search){

            String q="select * from studentleave where rollno='"+
                    choiceRollNo.getSelectedItem()+"'";

            try{
                Conn c = new Conn();
                ResultSet rs = c.statement.executeQuery(q);
                table.setModel(DbUtils.resultSetToTableModel(rs));

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }

        else if(e.getSource()==print){

            try{
                table.print(JTable.PrintMode.FIT_WIDTH);

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }

        else{
            setVisible(false);
        }
    }

    public static void main(String[] args){
        new StudentLeaveDetails();
    }
}