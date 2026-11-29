package FinalProject;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
/**
 * Man class that sets up and runs the different parts of the program
 */
public class AnimalRescueCenterProject 
{
	/**
	 * Main class that runs the set ups and runs the add to a file method
	 * @param args
	 */
	public static void main(String[] args) 
	{
		displayProgramSummary();
		try 
		{
			RescueCenter rescueCenter = new RescueCenter("Happy Trails Rescue ", 5);
			rescueSetUp("data.txt",rescueCenter);
			rescueCenter.writeAnimalsToFile("Animals.txt");
			runAnalysis(rescueCenter);
			
			
					} 
		catch (FileNotFoundException e) 
		{
			System.out.println("Could not find the file.");
		}
		
		
		System.out.println("results written to file");
		System.out.println("Animals: \"C:\\GitHubRepos\\CS Final\\Final\\Animals.txt\"");
		
	
	}
	/**
	 * displays a summary of what the program is going to do
	 */
	public static void displayProgramSummary()
	{
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");
		
		
	}
	/**
	 * Sets up all the animals by pulling the data from a file and adding to the rescue
	 * @param fileName
	 * @param rescue
	 * @throws FileNotFoundException
	 */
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
	/**
	 * Runs the analysis of the animals and then prints them to a console AND adds them to a file
	 * @param rescue
	 * @throws FileNotFoundException
	 */
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{
		rescue.displayAnimalResults();

		System.out.println("\n========== " + rescue.getRescueName() + " Food Analysis ==========");
		System.out.println("Total number of animals: " + rescue.getAnimalCount());
		System.out.printf("Total weekly food required: %.2f cups%n", rescue.calculateTotalWeeklyFood());

		double average = rescue.calculateAverageDailyFood();
		System.out.printf("Average daily food amount: %.2f cups%n", average);
		rescue.displayAnimalsAtOrAboveAverageDailyFood(average);
		System.out.println("========================================");

		String outputFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outputFileName);
	}
	
	
	
	
}
/**
 * Class that is used to create the different animals in the rescue
 */
class Animal
{
	
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
	/**
	 * Method used to create the animals
	 * @param name
	 * @param species
	 * @param weight
	 * @param dailyFoodAmount
	 */
	public Animal(String name, String species, double weight,double dailyFoodAmount)
	{
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
	}
	/**
	 * used to assign the name to the animal
	 * @return the animals name 
	 */
	public String getName()
	{
		return name;
	}
	/**
	 * used to assign the species of the animal
	 * @return the animals species
	 */
	public String getSpecies()
	{
		return species;
	}
	/**
	 * used to assign the weight of the animal
	 * @return the animals weight
	 */
	public double getWeight()
	{
		return weight;
	}
	/**
	 * used to assign the animals daily food amount
	 * @return the animals daily food amount
	 */
	public double getDailyFoodAmount()
	{
		return dailyFoodAmount;
	}
	/**
	 * used to calculate the weekly food amount of each animal
	 * @param dailyFoodAmount
	 * @return the weekly food amount 
	 */
	public double CalculateWeeklyFood(double dailyFoodAmount)
	{
		double weeklyFood = dailyFoodAmount * 7;
		return weeklyFood;
	}
	/**
	 * determines the weight category's of the animals
	 * @param weight
	 * @return the animals weight category
	 */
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
	/**
	 *  displays the animal analysis
	 */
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
/**
 * Class that creates the animal rescue
 */
class RescueCenter
{
	private String rescueName;
	private int animalCount;
	private Animal[] animals = new Animal[animalCount];
	/**
	 * creates the animal rescue its self 
	 * @param rescueName
	 * @param maxAnimals
	 */
	public RescueCenter(String rescueName,int maxAnimals)
	{
		this.rescueName = rescueName;
		this.animalCount = 0;
		animals = new Animal[maxAnimals];
	}
	/**
	 * used to assign the rescue name 
	 * @return the rescues name 
	 */
	public String getRescueName()
	{
		return rescueName;
	}
	/**
	 * used to assign the animal count
	 * @return the animal count 
	 */
	public int getAnimalCount()
	{
		return animalCount;
	}
	/**
	 * used to add an animal to the animal rescue
	 * @param animal
	 */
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
	/**
	 * displays the animals summary 
	 */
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
	/**
	 * used to calculate the total weekly food of all animals
	 * @return the total weekly food amount
	 */
	public double calculateTotalWeeklyFood()
	{
		double TotalWeeklyFood = 0;
		
		for(int i = 0; i < animalCount; i++)
		{
			TotalWeeklyFood += animals[i].CalculateWeeklyFood(animals[i].getDailyFoodAmount());
		}
		return TotalWeeklyFood;
	}
	/**
	 * used to calculate the average daily food of all animals
	 * @return the average daily food
	 */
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
	/**
	 * used to display the animals at or above the average daily food amount 
	 * @param average
	 */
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
	/**
	 * used to write all animal summaries to a file 
	 * @param fileName
	 * @throws FileNotFoundException
	 */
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
