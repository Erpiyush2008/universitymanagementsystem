package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import net.proteanit.sql.DbUtils;

public class StudentDetails extends JFrame implements ActionListener {

    Choice choice;
    JTable table;
    JButton search, print, update, addButton, cancel;

    StudentDetails(){

        getContentPane().setBackground(new Color(210,252,218));

        JLabel heading = new JLabel("Search by Roll Number");
        heading.setBounds(20,20,150,20);
        add(heading);

        choice = new Choice();
        choice.setBounds(180,20,150,20);
        add(choice);

        try{
            Conn c = new Conn();
            ResultSet resultSet = c.statement.executeQuery("select * from student");

            while(resultSet.next()){
                choice.add(resultSet.getString("rollno"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        table = new JTable();

        try{
            Conn c = new Conn();
            ResultSet resultSet = c.statement.executeQuery("select * from student");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        JScrollPane js = new JScrollPane(table);
        js.setBounds(0,100,900,600);
        add(js);

        // Search Button
        search = new JButton("Search");
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);

        // Print Button
        print = new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);

        // Add Button
        addButton = new JButton("Add");
        addButton.setBounds(220,70,80,20);
        addButton.addActionListener(this);
        add(addButton);

        // Update Button
        update = new JButton("Update");
        update.setBounds(320,70,80,20);
        update.addActionListener(this);
        add(update);

        // Cancel Button
        cancel = new JButton("Cancel");
        cancel.setBounds(420,70,80,20);
        cancel.addActionListener(this);
        add(cancel);

        setLayout(null);
        setSize(900,700);
        setLocation(300,100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == search){

            String q = "select * from student where rollno = '"+choice.getSelectedItem()+"'";

            try{
                Conn c = new Conn();
                ResultSet resultSet = c.statement.executeQuery(q);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));

            }catch(Exception E){
                E.printStackTrace();
            }

        } else if(e.getSource() == print){

            try{
                table.print();
            }catch(Exception E){
                E.printStackTrace();
            }

        } else if(e.getSource() == addButton){

            setVisible(false);
            new AddStudent();

        } else if(e.getSource() == update){


        } else{

            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentDetails();
    }
}