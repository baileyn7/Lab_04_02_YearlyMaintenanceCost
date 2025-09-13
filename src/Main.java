//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        double summerMaintenanceCost = 632.20;
        double springMaintenanceCost = 1042.63;
        double fallMaintenanceCost = 341.56;
        double winterMaintenanceCost = 405.21;
        double totalMaintenanceCost = summerMaintenanceCost + springMaintenanceCost + fallMaintenanceCost + winterMaintenanceCost;

        System.out.println("The maintenance costs for summer " +summerMaintenanceCost + ", spring " + springMaintenanceCost + ", fall " + fallMaintenanceCost + ", and winter " + winterMaintenanceCost + " added up is " + totalMaintenanceCost + " dollars.");
    }
}