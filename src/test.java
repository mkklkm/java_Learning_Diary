import java.util.Scanner;
public class test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //输入班级人数
        System.out.println("请输入班级人数：");
        int n = scanner.nextInt();
        //初始化数值
        int sum = 0;
        int max = 0;
        int min = 0;
        int passCount = 0;

        //循环输入每个学生的成绩
        for (int i = 1; i <= n; i++) {
            System.out.println("请输入第" + i + "个成绩：");
            int score = scanner.nextInt();
            //累加总分
            sum += score;
            //更新最高分
            if (score > max) {
                max = score;
            }
            //更新最低分
            if (score < min) {
                min = score;
            }
            //统计及格人数
            if (score >= 60) {
                passCount++;
            }
        }
        //计算平均分
        double average = (double) sum / n;
        //输出结果
        System.out.println("平均分：" + String.format("%.2f", average));
        System.out.println("最高分：" + max);
        System.out.println("最低分：" + min);
        System.out.println("及格人数：" + passCount);

        scanner.close();
        }
    }


