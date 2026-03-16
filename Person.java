class Person 
{

    void displayPersonalDetails() 
	{
        System.out.println("sName: Lasini");
        System.out.println("sId: 112");
        System.out.println("sAge: 18");
   	 }

    void displayQualificationDetails() 
	{
        System.out.println("Qualification: B.Tech");
        System.out.println("Branch: AIML");
   	 }
class PersonDemo
{

    public static void main(String[] args)
	 {
        Person p = new Person();

        p.displayPersonalDetails();
        System.out.println();
        p.displayQualificationDetails();
    	}
}
}