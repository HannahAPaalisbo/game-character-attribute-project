import java.util.Scanner;

public class AttackSpeed
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner (System.in);

        System.out.print("Enter the base attack speed: ");
        double baseAttckSpd = input.nextDouble();

        System.out.print("Enter the bonus attack speed %: ");
        double bonusAttckSpd = input.nextDouble();
        
        System.out.print("Enter the level: ");
        int level = input.nextInt();

        double bonusAttackSpeed, charAttckSpd;
        bonusAttackSpeed = bonusAttckSpd / 100;
        charAttckSpd = baseAttckSpd * (1 + (bonusAttackSpeed * (level - 1 )));

        System.out.printf("The character's current attack speed is %.3f", charAttckSpd);

    }
}