public class Student {
    //  学生标准javabean类
    //  姓名，性别，年龄，出生年月，家庭住址，班级，电话号码，宿舍号
    private String id;
    private String name;
    private String gender;
    private int age;
    private String birthday;
    private String address;
    private String grade;
    private String phone;
    private String dormitory;

    //  构造方法
    public Student() {}
    public Student(String id, String name, String gender, int age, String birthday, String address, String grade, String phone, String dormitory) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.birthday = birthday;
        this.address = address;
        this.grade = grade;
        this.phone = phone;
        this.dormitory = dormitory;
    }

    //  Getter and Setter

    public String getId() {
        return this.id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getGender(){
        return this.gender;
    }
    public void setGender(String gender){
        this.gender = gender;
    }
    public int getAge(){
        return this.age;
    }
    public void setAge(int age){
        this.age = age;
    }
    public String getBirthday(){
        return this.birthday;
    }
    public void setBirthday(String birthday){
        this.birthday = birthday;
    }
    public String getAddress(){
        return this.address;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public String getGrade() {
        return grade;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getDormitory() {
        return dormitory;
    }
    public void setDormitory(String dormitory) {
        this.dormitory = dormitory;
    }
}