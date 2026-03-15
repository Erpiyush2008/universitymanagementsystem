package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class UpdateStudent extends JFrame implements ActionListener {

    JTextField textAddress, textPhone, textemail, textAadhar, textcourse, textbranch;
    JLabel rollText, textName, textfather, dobdb, textM10, textM12;
    JButton submit, cancel;
    Choice cRollNo;

    UpdateStudent(){

        getContentPane().setBackground(new Color(230,210,252));

        JLabel heading = new JLabel("Update Student Details");
        heading.setBounds(50,20,500,40);
        heading.setFont(new Font("serif",Font.BOLD,35));
        add(heading);

        JLabel rollno = new JLabel("Select Roll Number");
        rollno.setBounds(50,80,200,20);
        rollno.setFont(new Font("serif",Font.PLAIN,20));
        add(rollno);

        cRollNo = new Choice();
        cRollNo.setBounds(250,80,200,20);
        add(cRollNo);

        try{
            Conn c = new Conn();
            ResultSet rs = c.statement.executeQuery("select * from student");
            while(rs.next()){
                cRollNo.add(rs.getString("rollno"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel name = new JLabel("Name");
        name.setBounds(50,150,100,30);
        name.setFont(new Font("serif",Font.BOLD,20));
        add(name);

        textName = new JLabel();
        textName.setBounds(200,150,150,30);
        add(textName);

        JLabel fname = new JLabel("Father Name");
        fname.setBounds(400,150,200,30);
        fname.setFont(new Font("serif",Font.BOLD,20));
        add(fname);

        textfather = new JLabel();
        textfather.setBounds(600,150,150,30);
        add(textfather);

        JLabel roll = new JLabel("Roll Number");
        roll.setBounds(50,200,200,30);
        roll.setFont(new Font("serif",Font.BOLD,20));
        add(roll);

        rollText = new JLabel();
        rollText.setBounds(200,200,150,30);
        add(rollText);

        JLabel dob = new JLabel("Date of Birth");
        dob.setBounds(400,200,200,30);
        dob.setFont(new Font("serif",Font.BOLD,20));
        add(dob);

        dobdb = new JLabel();
        dobdb.setBounds(600,200,150,30);
        add(dobdb);

        JLabel address = new JLabel("Address");
        address.setBounds(50,250,200,30);
        address.setFont(new Font("serif",Font.BOLD,20));
        add(address);

        textAddress = new JTextField();
        textAddress.setBounds(200,250,150,30);
        add(textAddress);

        JLabel phone = new JLabel("Phone");
        phone.setBounds(400,250,200,30);
        phone.setFont(new Font("serif",Font.BOLD,20));
        add(phone);

        textPhone = new JTextField();
        textPhone.setBounds(600,250,150,30);
        add(textPhone);

        JLabel email = new JLabel("Email");
        email.setBounds(50,300,200,30);
        email.setFont(new Font("serif",Font.BOLD,20));
        add(email);

        textemail = new JTextField();
        textemail.setBounds(200,300,150,30);
        add(textemail);

        JLabel M10 = new JLabel("Class X (%)");
        M10.setBounds(400,300,200,30);
        M10.setFont(new Font("serif",Font.BOLD,20));
        add(M10);

        textM10 = new JLabel();
        textM10.setBounds(600,300,150,30);
        add(textM10);

        JLabel M12 = new JLabel("Class XII (%)");
        M12.setBounds(50,350,200,30);
        M12.setFont(new Font("serif",Font.BOLD,20));
        add(M12);

        textM12 = new JLabel();
        textM12.setBounds(200,350,150,30);
        add(textM12);

        JLabel AadharNo = new JLabel("Aadhar Number");
        AadharNo.setBounds(400,350,200,30);
        AadharNo.setFont(new Font("serif",Font.BOLD,20));
        add(AadharNo);

        textAadhar = new JTextField();
        textAadhar.setBounds(600,350,150,30);
        add(textAadhar);

        JLabel course = new JLabel("Course");
        course.setBounds(50,400,200,30);
        course.setFont(new Font("serif",Font.BOLD,20));
        add(course);

        textcourse = new JTextField();
        textcourse.setBounds(200,400,150,30);
        add(textcourse);

        JLabel branch = new JLabel("Branch");
        branch.setBounds(400,400,200,30);
        branch.setFont(new Font("serif",Font.BOLD,20));
        add(branch);

        textbranch = new JTextField();
        textbranch.setBounds(600,400,150,30);
        add(textbranch);

        loadStudent();

        cRollNo.addItemListener(e -> loadStudent());

        submit = new JButton("Update");
        submit.setBounds(250,500,120,30);
        submit.setBackground(Color.black);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(450,500,120,30);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        add(cancel);

        setSize(900,650);
        setLocation(350,50);
        setLayout(null);
        setVisible(true);
    }

    void loadStudent(){
        try{
            Conn c = new Conn();
            String query = "select * from student where rollno='"+cRollNo.getSelectedItem()+"'";
            ResultSet rs = c.statement.executeQuery(query);

            if(rs.next()){
                textName.setText(rs.getString("name"));
                textfather.setText(rs.getString("fname"));
                dobdb.setText(rs.getString("dob"));
                textAddress.setText(rs.getString("address"));
                textPhone.setText(rs.getString("phone"));
                textemail.setText(rs.getString("email"));
                textM10.setText(rs.getString("class_X"));
                textM12.setText(rs.getString("class_XII"));
                textAadhar.setText(rs.getString("aadhar"));
                rollText.setText(rs.getString("rollno"));
                textcourse.setText(rs.getString("course"));
                textbranch.setText(rs.getString("branch"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource()==submit){

            String roll = rollText.getText();
            String address = textAddress.getText();
            String phone = textPhone.getText();
            String email = textemail.getText();
            String course = textcourse.getText();
            String branch = textbranch.getText();

            try{
                Conn c = new Conn();

                String query = "update student set address='"+address+"', phone='"+phone+"', email='"+email+"', course='"+course+"', branch='"+branch+"' where rollno='"+roll+"'";

                c.statement.executeUpdate(query);

                JOptionPane.showMessageDialog(null,"Student Details Updated");
                setVisible(false);

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }

        if(e.getSource()==cancel){
            setVisible(false);
        }
    }

    public static void main(String[] args){
        new UpdateStudent();
    }
}