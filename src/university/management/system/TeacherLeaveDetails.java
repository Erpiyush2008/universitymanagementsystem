package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public class TeacherLeaveDetails extends JFrame implements ActionListener {

    Choice choiceEmpId;
    JTable table;

    JButton search,cancel,print;

    TeacherLeaveDetails(){

        getContentPane().setBackground(new Color(250, 172, 206));

        JLabel heading = new JLabel("Search by Employee Id");
        heading.setBounds(20, 20, 150, 20);
        add(heading);

        choiceEmpId = new Choice();
        choiceEmpId.setBounds(180, 20, 150, 20);
        add(choiceEmpId);

        try {
            Conn c = new Conn();
            ResultSet resultSet = c.statement.executeQuery("select * from teacher");

            while (resultSet.next()) {
                choiceEmpId.add(resultSet.getString("empID"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable();

        try {
            Conn c = new Conn();
            ResultSet resultSet = c.statement.executeQuery("select * from teacherleave");

            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 100, 900, 600);
        add(jsp);

        search = new JButton("Search");
        search.setBounds(20, 70, 80, 20);
        search.addActionListener(this);
        add(search);

        print = new JButton("Print");
        print.setBounds(120, 70, 80, 20);
        print.addActionListener(this);
        add(print);

        cancel = new JButton("Cancel");
        cancel.setBounds(220, 70, 80, 20);
        cancel.addActionListener(this);
        add(cancel);

        setSize(900, 700);
        setLocation(300, 100);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == search) {

            String q = "select * from teacherleave where empID = '"
                    + choiceEmpId.getSelectedItem() + "'";

            try {
                Conn c = new Conn();
                ResultSet resultSet = c.statement.executeQuery(q);

                table.setModel(DbUtils.resultSetToTableModel(resultSet));

            } catch (Exception E) {
                E.printStackTrace();
            }
        }else if (e.getSource() == print) {

            try {
                table.print();

            } catch (Exception E) {
                E.printStackTrace();
            }

        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new TeacherLeaveDetails();
    }
}