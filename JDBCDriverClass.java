class JDBCDriverClass
{
  	public static void main(String[] args)
	{
		JDBCOperations j = new JDBCOperations();
		int res = 0;
		/*System.out.println("1. Create Table 2. Insert Data 3. Retrieve Data");
		System.out.println("Enter your opion: ");
		Scanner s = new scanner(System.in);
		int opt = s.nextInt(); */
		String query = "insert into studinfo values(2, 'maganti', 'M.Tech')";
		res = j.insertDataToDB(query);

		//4. Getting Results
		if(res == 1)
			System.out.println("1 row inserted successfully");
		else
			System.out.println("Unsuccessful");


	}

}