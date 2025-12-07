package cakmak_lab13;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.stream.*;

public class lab13
{
	private static ArrayList<Integer> integerArrayList;
	public void readData(String filename)
	{
		integerArrayList = new ArrayList<Integer>();
		try(BufferedReader reader = new BufferedReader(new FileReader(filename)))
		{
			String line;
			while((line = reader.readLine()) != null)
			{
				Integer num = Integer.parseInt(line);
				integerArrayList.add(num);
			}
			reader.close();
		}catch(IOException e)
		{
		}
	}
	public long getTotalCount()
	{
		return integerArrayList.stream().count();
	}
	public long getOddCount()
	{
		return integerArrayList.stream().filter(n -> n % 2 != 0).count();
	}
	public long getEvenCount()
	{
		return integerArrayList.stream().filter(n -> n % 2 == 0).count();
	}
	public long getDistinctGreaterThanFiveCount()
	{
		return integerArrayList.stream().filter(n -> n > 5).distinct().count();
	}
	public Integer[] getResult1()
	{
		return integerArrayList.stream().filter(n -> n % 2 == 0 && n > 5 && n < 50).sorted().toArray(Integer[]::new);
	}
	public Integer[] getResult2()
	{
		return integerArrayList.stream().map(n -> n * n * 3).limit(50).toArray(Integer[]::new);
	}
	public Integer[] getResult3()
	{
		return integerArrayList.stream().filter(n -> n % 2 != 0).map(n -> n * 2).sorted().skip(20).distinct().toArray(Integer[]::new);
	}
}