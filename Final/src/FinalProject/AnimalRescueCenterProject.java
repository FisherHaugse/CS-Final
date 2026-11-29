package FinalProject;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class AnimalRescueCenterProject 
{
	public static void main(String[] args) 
	{
		displayProgramSummary();
		try 
		{
			RescueCenter rescueCenter = new RescueCenter("name", 12);
			rescueSetUp("data.txt",rescueCenter);
			rescueCenter.writeAnimalsToFile("Animals.txt");
			runAnalysis(rescueCenter);
			
			rescueCenter.displayAnimalResults();
					} 
		catch (FileNotFoundException e) 
		{
			System.out.println("Could not find the file.");
		}
		
		Animal animals = new Animal("","",0.0,0.0);
		animals.displayAnimalAnalysis();
		System.out.println("results written to files");
		System.out.println("Animals: \"C:\\GitHubRepos\\CS Final\\Final\\Animals.txt\"");
		System.out.println("Analysis: \"C:\\GitHubRepos\\CS Final\\Final\\Analysis.txt\"");
	
	}
	
	public static void displayProgramSummary()
	{
		System.out.printf("**************************************\r\n"
				+ "Reads animal information from a text file\r\n"
				+ "Displays each animal's weight category and weekly food\r\n"
				+ "Calculates average daily and total weekly food\r\n"
				+ "Writes rescue information and analysis to a file\r\n"
				+ "");
		
		
	}
	public static void rescueSetUp(String fileName,RescueCenter rescue)throws FileNotFoundException
	{
		File AnimalFile = new File(fileName);
		Scanner fileScanner = new Scanner(AnimalFile);
		while(fileScanner.hasNext())
		{
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFoodAmount = fileScanner.nextDouble();
			Animal animal = new Animal(name,species,weight,dailyFoodAmount);
			//System.out.println(animal.getName());
			rescue.addAnimal(animal);
		}
		fileScanner.close();
	}
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{
		PrintWriter output = new PrintWriter("Analysis.txt");
		output.println("Analysis");
		output.println("Total number of animals: " + rescue.getAnimalCount());
		output.println("Total weekly food: " + rescue.calculateTotalWeeklyFood());
		output.println("Average daily food amount: " + rescue.calculateAverageDailyFood());
		output.println("Animals at or above the average daily food amount ");
		Scanner fileScanner = new Scanner(new File("data.txt"));
		while(fileScanner.hasNext())
		{
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFoodAmount = fileScanner.nextDouble();
			
			
			if(dailyFoodAmount >= rescue.calculateAverageDailyFood())
			{
				output.printf("%s: %.2f cups \n", name, dailyFoodAmount);
			}
		}
		output.close();
		fileScanner.close();
	}
	
	
	
}
class Animal
{
	
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
	
	public Animal(String name, String species, double weight,double dailyFoodAmount)
	{
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
	}
	
	public String getName()
	{
		return name;
	}
	public String getSpecies()
	{
		return species;
	}
	public double getWeight()
	{
		return weight;
	}
	public double getDailyFoodAmount()
	{
		return dailyFoodAmount;
	}
	
	public double CalculateWeeklyFood(double dailyFoodAmount)
	{
		double weeklyFood = dailyFoodAmount * 7;
		return weeklyFood;
	}
	public String DetermineWeightCategory(double weight)
	{
		String type;
		if(weight >= 100)
		{
			type = "Extra Large";
		}
		else if(weight >= 50)
		{
			type = "Large";
		}
		else if(weight >= 20)
		{
			type = "Medium";
		}
		else
		{
			type = "Small";
		}
		return type;
	}
	public void displayAnimalAnalysis()
	{
		try 
	{
		Scanner analysisscanner = new Scanner(new File("Analysis.txt"));
		while(analysisscanner.hasNextLine())
		{
			System.out.println(analysisscanner.nextLine());
		}
	} 
	catch(FileNotFoundException e)
	{
		System.out.println("Could not find the file.");

	}
	}
	
}

class RescueCenter
{
	private String rescueName;
	private int animalCount;
	private Animal[] animals = new Animal[animalCount];
	
	public RescueCenter(String rescueName,int maxAnimals)
	{
		this.rescueName = rescueName;
		this.animalCount = 0;
		animals = new Animal[maxAnimals];
	}
	public String getRescueName()
	{
		return rescueName;
	}
	public int getAnimalCount()
	{
		return animalCount;
	}
	public void addAnimal(Animal animal)
	{
		if(animalCount < animals.length)
		{
			animals[animalCount] = animal;
			animalCount++;
		}
		else
		{
			System.out.println("Rescue center is full");
		}
	}
	public void displayAnimalResults()
	{
		try {
			Scanner animalscanner = new Scanner(new File("Animals.txt"));
			while(animalscanner.hasNextLine())
			{
				System.out.println(animalscanner.nextLine());

			}
			
			
		} 
		catch(FileNotFoundException e)
		{
			System.out.println("Could not find the file.");

		}
	}
	
	public double calculateTotalWeeklyFood()
	{
		double TotalWeeklyFood = 0;
		
		for(int i = 0; i < animalCount; i++)
		{
			TotalWeeklyFood += animals[i].CalculateWeeklyFood(animals[i].getDailyFoodAmount());
		}
		return TotalWeeklyFood;
	}
	public double calculateAverageDailyFood()
	{
		double TotalDailyFood = 0;
		for(int i = 0; i < animalCount; i++)
		{
			TotalDailyFood = TotalDailyFood + animals[i].getDailyFoodAmount();
		}
		double DailyAverage = TotalDailyFood / animalCount;
		return DailyAverage;
	}
	public void displayAnimalsAtOrAboveAverageDailyFood(double average)
	{	
		System.out.println("Animals at or above average");
		for(int i = 0; i < animalCount; i++)
		{
			if (animals[i].getDailyFoodAmount() >= average)
			{
				System.out.printf("%s: %.2f cups \n", animals[i].getName(), animals[i].getDailyFoodAmount());
				
			}
		}
	}
	public void writeAnimalsToFile(String fileName) throws FileNotFoundException
	{
		PrintWriter output = new PrintWriter(fileName);
		output.println("===================" + rescueName + "===================");
		output.println("");
		output.println("Rescue name: " + rescueName);
		output.println("Max number of animals: " + animals.length);
		output.println("Current number of animals: " + animalCount);
		output.println("");
		for(int i = 0; i < animalCount; i++)
		{
		output.println("Name: "+ animals[i].getName());
		output.println("Speices: "+ animals[i].getSpecies());
		output.println("Weight: "+ animals[i].getWeight());
		output.println("Weight Catagory: "+ animals[i].DetermineWeightCategory(animals[i].getWeight()));
		output.println("Daily Food Amount: "+ animals[i].getDailyFoodAmount());
		output.println("Weekly Food Amount: " + animals[i].getDailyFoodAmount() * 7);
		output.println("-----------------------------");
		}
		output.close();
	}
}
