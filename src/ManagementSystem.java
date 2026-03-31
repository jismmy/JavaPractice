import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class ManagementSystem {
    //  定义数据文件路径常量
    private static final String FILE_PATH = "students.txt";
    public static void main(String[] args) {
        /*
        方法：

        welcome()方法：打印欢迎菜单

        addStu(ArrayList<Student> list, Scanner sc)方法:实现添加学生功能

        deleteStu(ArrayList<Student> list, Scanner sc)方法：实现删除学生功能

        modifyStu(ArrayList<Student> list, Scanner sc)方法：实现修改学生信息功能

        querySingleStu(ArrayList<Student> list, Scanner sc)方法：实现查询单个学生功能

        queryAllStu(ArrayList<Student> list)方法：实现查询所有学生功能（预览整张信息表）

        saveToFile(ArrayList<Student> list)方法：实现保存数据到文件功能

        exitSystem(ArrayList<Student> list)方法：实现安全退出系统功能

         */

        // 创建集合
        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // 加载文件
        loadFromFile(list);

        while (true){
            // 欢迎界面
            welcome();

            int choice = sc.nextInt();

            // 检测用户选择
            switch (choice){
                case 1:
                    addStu(list, sc);       //  添加学生
                    break;
                case 2:
                    deleteStu(list, sc);    //  删除学生
                    break;
                case 3:
                    modifyStu(list, sc);    //  修改学生信息
                    break;
                case 4:
                    querySingleStu(list, sc);// 查询单个学生
                    break;
                case 5:
                    queryAllStu(list);      // 查询所有学生
                    break;
                case 6:
                    saveToFile(list);       // 保存数据到文件
                    System.out.println("保存成功！");
                    break;
                case 7:
                    exitSystem(list);

                default:
                    System.out.println("输入错误！请重新输入！");
                    break;
            }
        }
    }

    // 加载文件
    private static void loadFromFile(ArrayList<Student> list) {
        /*
        1.
        创建 File 对象
        2.
        使用 try-with-resources 自动关闭 BufferedReader
        3.
        处理 IO 异常
         */
        File file = new File(FILE_PATH);
        // 检查文件是否存在
        if (!file.exists()) {
            System.out.println("首次使用系统，将创建新的数据文件。");
            return;  // 文件不存在，直接返回
        }
        // 使用 BufferedReader 逐行读取文件
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            // 循环读取每一行数据
            while ((line = br.readLine()) != null) {
                // 使用逗号分隔每行数据
                String[] parts = line.split(",");

                // 验证数据格式是否正确（应该有 9 个字段）
                if (parts.length == 9) {
                    // 创建学生对象并设置各个属性
                    Student stu = new Student();
                    stu.setId(parts[0].trim());    // 解析学号时去除空格
                    stu.setName(parts[1]);         // 姓名
                    stu.setGender(parts[2]);       // 性别
                    stu.setAge(Integer.parseInt(parts[3]));  // 年龄（转换为整数）
                    stu.setBirthday(parts[4]);     // 出生年月
                    stu.setAddress(parts[5]);      // 家庭住址
                    stu.setGrade(parts[6]);        // 班级
                    stu.setPhone(parts[7]);        // 电话
                    stu.setDormitory(parts[8]);    // 宿舍号

                    // 将学生对象添加到集合
                    list.add(stu);
                }
            }
            System.out.println("已从文件加载 " + list.size() + " 条学生记录。");
        } catch (IOException e) {
            // 捕获 IO 异常并提示用户
            System.out.println("文件读取失败：" + e.getMessage());
        }
    }

    // 保存数据到文件
    private static void saveToFile(ArrayList<Student> list) {
        /*
        1.
        创建 BufferedWriter 对象
        2.
        使用 BufferedWriter 写入文件
        3.
        使用 try-with-resources 自动关闭 BufferedWriter
        4.
        处理 IO 异常
         */
        // 使用 BufferedWriter 写入文件
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            // 遍历集合中的每个学生对象
            for (Student stu : list) {
                // 将学生信息按 CSV 格式写入（逗号分隔）
                bw.write(stu.getId() + "," +
                        stu.getName() + "," +
                        stu.getGender() + "," +
                        stu.getAge() + "," +
                        stu.getBirthday() + "," +
                        stu.getAddress() + "," +
                        stu.getGrade() + "," +
                        stu.getPhone() + "," +
                        stu.getDormitory());
                bw.newLine();  // 换行
            }
            System.out.println("数据已成功保存到文件：" + FILE_PATH);
        } catch (IOException e) {
            // 捕获 IO 异常并提示用户
            System.out.println("文件保存失败：" + e.getMessage());
        }
    }

    // 退出系统
    private static void exitSystem(ArrayList<Student> list) {
        saveToFile(list);
        System.exit(0);
    }

    // 查询所有学生
    private static void queryAllStu(ArrayList<Student> list) {
        /*
        1.
        判断集合是否为空
        2.
        遍历集合中的每个学生对象并打印
         */
        System.out.println("\n=========== 所有学生信息表 ===========");

        // 检查集合是否为空
        if (list.isEmpty()) {
            System.out.println("暂无学生记录！");
            return;
        }

        // 打印表头（使用格式化输出对齐）
        System.out.printf("%-10s %-10s %-6s %-6s %-12s %-20s %-15s %-15s %-10s%n",
                "学号", "姓名", "性别", "年龄", "出生年月", "家庭住址", "班级", "电话", "宿舍号");
        System.out.println("---------------------------------------------------------------------------------------------");

        // 遍历集合并打印每个学生的信息
        for (Student stu : list) {
            System.out.printf("%-10s %-10s %-6s %-6d %-12s %-20s %-15s %-15s %-10s%n",
                    stu.getId(), stu.getName(), stu.getGender(), stu.getAge(),
                    stu.getBirthday(), stu.getAddress(), stu.getGrade(),
                    stu.getPhone(), stu.getDormitory());
        }
        System.out.println("=============================================================================================");
        System.out.println("共 " + list.size() + " 条记录\n");
    }

    // 查询单个学生
    private static void querySingleStu(ArrayList<Student> list, Scanner sc) {
        /*
        1.id检索
        查询是否存在用户输入的id
        2.
        使用getter方法一一输出打印
         */
        System.out.println("-----------查询学生功能------------");
        System.out.println("请输入需要查询的学生的学号：");

        // 获取用户输入的学号
        String id = sc.next().trim();

        // 验证输入是否为空
        if (id.isEmpty()) {
            System.out.println("输入的学号不能为空！");
            return;
        }

        // 遍历集合查找匹配的学生
        for (Student stu : list) {
            if (stu.getId().equals(id)) {
                // 找到学生，显示详细信息
                System.out.println("\n找到该学生信息：");
                System.out.println("学号：" + stu.getId());
                System.out.println("姓名：" + stu.getName());
                System.out.println("性别：" + stu.getGender());
                System.out.println("年龄：" + stu.getAge());
                System.out.println("出生年月：" + stu.getBirthday());
                System.out.println("家庭住址：" + stu.getAddress());
                System.out.println("班级：" + stu.getGrade());
                System.out.println("电话：" + stu.getPhone());
                System.out.println("宿舍号：" + stu.getDormitory());
                return;  // 找到后直接返回
            }
        }
        // 遍历结束未找到
        System.out.println("不存在这个学生！");
    }

    // 修改学生信息
    private static void modifyStu(ArrayList<Student> list, Scanner sc) {
        /*
        1.id检索
        查询是否存在用户输入的id
        2.
        存在则提示用户输入修改后的新信息，不存在则提示不存在
        3.
        使用setter方法一一修改，最后提示修改成功
         */
        System.out.println("-----------修改学生信息功能------------");
        System.out.println("请输入需要修改的学生的学号：");

        // 获取要修改的学生学号
        String id = sc.next().trim();
        sc.nextLine();  // 清除缓冲区中的换行符
        int index = getIndex(list, id);  // 获取该学生在集合中的索引

        // 判断是否找到该学生
        if (index != -1) {
            Student stu = list.get(index);
            System.out.println("\n找到学生：" + stu.getName() + "，请输入新信息（直接回车表示不修改）：");

            // 以下每个字段都采用相同逻辑：
            // 1. 显示原值
            // 2. 获取新输入（年龄不合规则不修改）
            // 3. 如果不为空则更新

            System.out.print("姓名（原：" + stu.getName() + "）：");
            String newName = sc.nextLine().trim();
            if (!newName.isEmpty()) {
                stu.setName(newName);
            }

            System.out.print("性别（原：" + stu.getGender() + "）：");
            String newGender = sc.nextLine().trim();
            if (!newGender.isEmpty()) {
                stu.setGender(newGender);
            }

            System.out.print("年龄（原：" + stu.getAge() + "）：");
            String newAgeStr = sc.nextLine().trim();
            if (!newAgeStr.isEmpty()) { // 仅当输入非空时才转换
                try {
                    int newAge = Integer.parseInt(newAgeStr);
                    stu.setAge(newAge);
                } catch (NumberFormatException e) {
                    System.out.println("年龄格式错误，保留原年龄！");
                }
            }

            System.out.print("出生年月（原：" + stu.getBirthday() + "）：");
            String newBirthday = sc.nextLine().trim();
            if (!newBirthday.isEmpty()) {
                stu.setBirthday(newBirthday);
            }

            System.out.print("家庭住址（原：" + stu.getAddress() + "）：");
            String newAddress = sc.nextLine().trim();
            if (!newAddress.isEmpty()) {
                stu.setAddress(newAddress);
            }

            System.out.print("班级（原：" + stu.getGrade() + "）：");
            String newGrade = sc.nextLine().trim();
            if (!newGrade.isEmpty()) {
                stu.setGrade(newGrade);
            }

            System.out.print("电话（原：" + stu.getPhone() + "）：");
            String newPhone = sc.nextLine().trim();
            if (!newPhone.isEmpty()) {
                stu.setPhone(newPhone);
            }

            System.out.print("宿舍号（原：" + stu.getDormitory() + "）：");
            String newDormitory = sc.nextLine().trim();
            if (!newDormitory.isEmpty()) {
                stu.setDormitory(newDormitory);
            }

            System.out.println("\n修改成功！");
            saveToFile(list);  // 保存修改到文件
        } else {
            System.out.println("不存在这个学生！");
        }
    }

    // 删除学生
    private static void deleteStu(ArrayList<Student> list, Scanner sc) {
        /*
        1.id检索
        查询是否存在用户输入的id
        2.
        存在则记录index,并使用remove(index);方法删除
        3.
        没找到则提示不存在
        4.
        提示删除成功
         */
        System.out.println("-----------删除学生功能------------");
        System.out.println("请输入需要删除的学生的学号：");

        // 获取要删除的学生学号
        String id = sc.next().trim();
        int index = getIndex(list, id);

        // 判断是否找到该学生
        if (index != -1) {
            // 显示学生姓名并要求确认
            System.out.println("找到学生：" + list.get(index).getName());
            System.out.print("确认删除吗？(y/n)（输入除了y/Y以外的字符默认不删除）：");
            String confirm = sc.next().trim();

            // 只有用户输入'y'或'Y'才执行删除
            if (confirm.equalsIgnoreCase("y")) {
                list.remove(index);  // 从集合中删除
                System.out.println("删除成功！");
                saveToFile(list);    // 保存到文件
            } else {
                System.out.println("已取消删除操作。");
            }
        } else {
            System.out.println("不存在这个学生！");
        }
    }

    // 添加学生
    private static void addStu(ArrayList<Student> list, Scanner sc) {
        /*
        1、id查重
        用户在系统的提示下输入id后，程序会遍历现有学生集合，判断该id是否已存在，若存在，则要求重新输入
        2、输入与校验
        依次输入姓名、年龄、住址等，并对每个输入的字段进行基础校验（如非空、年龄范围····）
        3、创建对象并添加
        所有信息合规之后，创建新的学生对象，并将这些信息添加到集合中
         */

        System.out.println("-----------添加学生功能----------");

        String id = "";//  定义一个空字符串来接收学生id


        while (true) {
            System.out.println("请输入学生Id：");
            id = sc.next().trim();
            // 检查学号是否为空
            if (id.isEmpty()) {
                System.out.println("学号不能为空！");
                continue;
            }
            // 检查学号是否已存在
            boolean flag = contains(list,id);
            if(flag){//  存在该id,提示重新输入
                System.out.println("该ID已存在，请重新输入！");
            }else{
                break;//  不存在则跳出循环
            }
        }

        //  判断学生姓名是否为空
        System.out.println("请输入学生姓名：");
        String name = "";
        while (true) {
            name = sc.next().trim();
            if (name.isEmpty()) {//  输入姓名为空
                System.out.println("姓名不能为空，请重新输入！");
            }else{
                break;//  姓名不为空，跳出循环
            }
        }

        // 学生性别
        System.out.print("请输入学生性别（男/女）：");
        String gender = sc.next().trim();
        while (!gender.equals("男") && !gender.equals("女")) {    // 校验性别
            System.out.println("性别只能输入“男”或“女”，请重新输入：");
            gender = sc.next().trim();
        }

        //  判断学生年龄是否在范围内
        System.out.println("请输入学生年龄：");
        while (!sc.hasNextInt()) {
            System.out.println("请输入有效的数字！年龄输入无效，请重新输入：");
            sc.next();  // 清除无效输入
        }
        int age = sc.nextInt();
        while (true) {
            if (age < 10 || age > 20) {//  年龄设置为10 - 20之间
                System.out.println("学生年龄不在 10 - 20 岁之间，请重新输入！");
                age = sc.nextInt();
            }else{
                break;
            }
        }

        // 学生出生年月
        System.out.print("请输入学生出生年月（格式：1980年6月5日）：");
        String birthday = sc.next().trim();
        while (!birthday.matches("\\d{4}年\\d{1,2}月\\d{1,2}日")) {
            System.out.println("请输入正确的出生年月格式（格式：1980年6月5日），请重新输入：");
            birthday = sc.next().trim();
        }

        //  判断学生家庭地址是否为空
        System.out.println("请输入学生地址：");
        String address = "";
        while (true) {
            address = sc.next().trim();
            if (address.isEmpty()) {//  输入地址为空
                System.out.println("地址不能为空，请重新输入！");
            }else{
                break;//  地址不为空，跳出循环
            }
        }

        // 学生班级
        System.out.print("请输入学生班级：");
        String grade = sc.next().trim();

        // 学生电话
        System.out.print("请输入学生电话：");
        String phone = sc.next().trim();

        // 学生宿舍号
        System.out.print("请输入学生宿舍号：");
        String dormitory = sc.next().trim();

        //  创建学生对象并用带参构造方法对属性赋值
        Student student = new Student(id, name, gender, age, birthday, address, grade, phone, dormitory);
        //  将新建学生对象加入集合
        list.add(student);
        //  提示用户添加成功
        System.out.println("学生信息添加成功！");
        // 保存
        saveToFile(list);
    }

    // id检索
    private static int getIndex(ArrayList<Student> list, String id){
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getId().equals(id)){
                return i;
            }
        }
        return -1;
    }

    private static boolean contains(ArrayList<Student> list, String id) {
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getId().equals(id)){
                return true;
            }
        }
        return false;
    }
    private static void welcome() {
        /*
        添加学生信息
        删除学生信息
        修改学生信息
        查询单个学生信息
        查询所有学生信息
        退出学生信息管理系统并保存文件
         */
        System.out.println("\n========== 欢迎使用学生管理系统 ==========");
        System.out.println("1. 添加学生信息");
        System.out.println("2. 删除学生信息");
        System.out.println("3. 修改学生信息");
        System.out.println("4. 查询单个学生信息");
        System.out.println("5. 查询所有学生信息");
        System.out.println("6. 保存文件");
        System.out.println("7. 退出学生信息管理系统并保存文件");

        System.out.println("请输入你的选择：");
    }
}
