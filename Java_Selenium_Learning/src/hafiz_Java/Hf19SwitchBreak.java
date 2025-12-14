package hafiz_Java;

public class Hf19SwitchBreak {

	public static void main(String[] args) {
		int week =6; // we need to write number of what ever case we needs to print, outside the range will print default
		System.out.print("The day of the week is ");
		switch(week)
		{
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		case 4:
			System.out.println("Thursday");
			break;
		default:
			System.out.println("Not within the range"); 
			break; // optional as it is in the end
			// we need to use break for default statement only if break is not in the end.
		}

	}

}
