public class student{
    private int id;
    private String name;
    private String course;
public student(int id,String name,String course){
    this.id=id;
    this.name=name;
    this.course=course;
}
//getters(values)
public int getId(){
    return id;
}
public String getName(){
    return name;
}
public String getCourse(){
    return course;
}
//if any change can modify it in this
public void setName(String name){
    this.name=name;
}
public void setCourse(String course){
    this.course=course;
}
//display
public void displayInfo(){
    System.out.printf("%-5d %-15s %-20s\n",id,name,course);

}
}

