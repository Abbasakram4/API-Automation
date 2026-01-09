package ForLOOPS;

public class TradionalForLOOP {

	public static void main(String[] args) {
		
		String[] names = {"Soumya","Ragavi","Mohamed"};

		//System.out.println(names[0]);
		//System.out.println(names[1]);
		// System.out.println(names[2]);
		
		System.out.println(names.length);
		
		// Index based 
		
		// where to start int i = 0 ;
		// where to end i < names.length ;
		// incremne or decrement i++ 
		
		for(int i = 0 ;i < names.length ;i++ )
		{
			System.out.println(names[i]);
		}
		
		String[] names1 = {"Soumya","Ragavi","Mohamed"};

		// where to start int i = names.length -1 ;
		// where to end  i >= 0;
		// incremne or decrement i--
		
		for(int i = names1.length -1 ;i >= 0;i--)
		{
			System.out.println(names1[i]);
		}
		
		
	}

}
