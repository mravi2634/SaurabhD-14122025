package hafiz_Java;
import hafiz_Java_Package.*; // This will import all the classes of that package that we imported
import hafiz_Java_Package.Hf41PackageClassSecond; // This will import only that particular class of package that we imported

class Hf41PackagesClassFirstMain {

	public static void main(String[] args) {
		Hf41PackagesClassFirst obj1 = new Hf41PackagesClassFirst();
		System.out.println(obj1.num1);
		Hf41PackageClassSecond obj2 = new Hf41PackageClassSecond();
		System.out.println(obj2.num2);

	}

}
