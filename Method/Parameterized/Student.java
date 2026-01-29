class Student {
    public static void main(String[] args) {
        details("ronak" , 22, 1234567890, "vansh123@gmail.com", 22,"Male"); 
    }
    
    public static void details(String name , int rollno , long phone , String email,int age , String gender) {
        
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }
}
