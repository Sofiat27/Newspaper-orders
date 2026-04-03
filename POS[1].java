/*
 * Created on: Sep 19, 2025
 *
 * ULID: <sagbool@ilstu.edu>
 * Class: IT 168 
 */
package edu.ilstu;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Random;
import java.util.Scanner;

/**
 * <insert class description here>
 *
 * @author <Sofiat Agboola;
 *
 */
public class POS

{

	/**
	 * @param args
	 */
	public static void main(String[] args)
	{

		final double YOUTH_TICKETS = 7.50;

		final double STUDENTS_TICKETS = 10.00;

		final double ADULT_TICKETS = 15.00;

		final double POPCORN = 3.65;

		final double SODA = 2.50;

		final double FOAM_FINGER = 9.99;

		final double TEAM_SCARF = 23.99;

		final double ADDITIONAL_DISCOUNT = 0.010;

		double donation;

		double popcornCost = 3.65;

		double DISCOUNT = 0.015;

		double youthTicketsCost = 7.50;

		double studentTicketsCost = 10.00;

		double adultTicketsCost = 15.00;

		double sodaCost = 2.50;

		double foamFingerCost = 9.99;

		double teamScarvesCost = 23.99;

		Scanner scan = new Scanner(System.in);

		int youthTickets;

		int adultTickets;

		int studentTickets;

		int popcornAmount;

		int sodaAmount;

		int foamFingersAmount;

		int teamScarvesAmount;

		int popcornQuantity = 0;

		int sodaQuantity = 0;

		int foamFingersQuantity = 0;

		int teamScarvesQuantity = 0;

		double promoCodeDiscount = 0;

		String name;

		String promocode;

		NumberFormat cf = NumberFormat.getCurrencyInstance();

		System.out.println("*******************************************************");
		System.out.println("***************Welcome to Bison Hockey!****************");
		System.out.println("*******************************************************");

		System.out.println("Please enter your full name: ");

		name = scan.nextLine();

		System.out.println("Enter the number of youth tickets: ");

		double youthTicketCount = scan.nextDouble();

		System.out.println("Enter the number of student tickets: ");

		double studentTicketCount = scan.nextDouble();

		System.out.println("Enter the number of adult tickets: ");

		double adultTicketCount = scan.nextDouble();

		System.out.println("Do you want popcorn (yes/no)? ");

		if (scan.next().equalsIgnoreCase("yes"))
		{

			System.out.println("How many popcorn do you want?");

			popcornQuantity = scan.nextInt();
		}

		System.out.println("Do you want soda (yes/no)?");

		if (scan.next().equalsIgnoreCase("yes"))
		{

			System.out.println("How many soda do you want?");

			sodaQuantity = scan.nextInt();
		}

		System.out.println("Do you want foam Fingers (yes/no)?");

		if (scan.next().equalsIgnoreCase("yes"))
		{

			System.out.println("How many Foam fingers do you want?");

			foamFingersQuantity = scan.nextInt();
		}

		System.out.println("Do you want team scarves (yes/no)?");

		if (scan.next().equalsIgnoreCase("yes"))
		{

			System.out.println("How many Team Scarves do you want?");

			teamScarvesQuantity = scan.nextInt();
		}

		System.out.println("Do you want to make a donation (enter amount or 0 for none)?");

		donation = scan.nextDouble();

		System.out.println("Do you have promo code (yes/no)?");

		System.out.println("Enter promo code:");

		promocode = scan.next();

		boolean validDiscount = true;

		if (promocode.equalsIgnoreCase("yes"))
		{

			if (promocode.equals("FREESCARF"))
			{
				teamScarvesQuantity -= 1;

				promoCodeDiscount = teamScarvesCost;
			}

			else if (promocode.equals("FREEPOPCORN"))
			{
				popcornQuantity -= 1;

				promoCodeDiscount = popcornCost;
			}

			else if (promocode.equals("FREESODA"))
			{
				sodaQuantity -= 1;

				promoCodeDiscount = sodaCost;
			}

			else if (promocode.equals("FREEFINGER"))
			{
				foamFingersQuantity -= 1;

				promoCodeDiscount = foamFingerCost;
			}

			else
			{
				validDiscount = false;

				System.out.println("Invalid code");
			}

		}

		else
		{
			validDiscount = false;
		}

		youthTicketsCost = youthTicketsCost * youthTicketCount;

		adultTicketsCost = adultTicketsCost * adultTicketCount;

		studentTicketsCost = studentTicketsCost * studentTicketCount;

		foamFingerCost = foamFingerCost * foamFingersQuantity;

		teamScarvesCost = teamScarvesCost * teamScarvesQuantity;

		sodaCost = sodaCost * sodaQuantity;

		popcornCost = popcornCost * popcornQuantity;

		double totalTickets = youthTicketsCost + adultTicketsCost + studentTicketsCost;

		double discountTicketCost = totalTickets + DISCOUNT + youthTicketsCost + adultTicketsCost + studentTicketsCost;

		double extrasSubtotal = popcornCost + sodaCost + foamFingerCost + teamScarvesCost;

		double totalExtraCost = DISCOUNT + popcornCost + sodaCost + foamFingerCost + teamScarvesCost;

		double tax = 0.09;

		tax = tax * (discountTicketCost + extrasSubtotal);

		double finalPrice = DISCOUNT + youthTicketsCost + adultTicketsCost + studentTicketsCost + popcornCost + sodaCost
				+ foamFingerCost + teamScarvesCost + tax;

		Random rand = new Random();

		int ticketIDNumbers = rand.nextInt(900) + 100;

		String firstAndLastNameLetter = "" + name.charAt(0) + name.charAt(name.indexOf(" ") + 1);

		DecimalFormat df = new DecimalFormat("00");

		String numberSequence = df.format(youthTicketCount) + df.format(studentTicketCount)
				+ df.format(adultTicketCount);

		System.out.println("==== Receipt ====");

		System.out.println(name);

		System.out.println("Youth Tickets: " + youthTicketCount + " with a total of " + cf.format(youthTicketsCost));

		System.out.println("Adult Tickets: " + adultTicketCount + " with a total of " + cf.format(adultTicketsCost));

		System.out.println(
				"Student Tickets: " + studentTicketCount + " with a total of " + cf.format(studentTicketCount));

		System.out.println("Total Tickets: " + cf.format(totalTickets));

		System.out.println("Discount: " + cf.format(DISCOUNT));

		System.out.println("Extras: \n" + " popCorn: " + popcornCost);

		System.out.println(" Soda: " + sodaCost);

		System.out.println(" Team Scarves: " + teamScarvesCost);

		System.out.println(" Foam Finger: " + foamFingerCost);

		System.out.println(" Extras Subtotal : " + cf.format(extrasSubtotal));

		if (validDiscount)
		{

			System.out.println("Promo Code: " + promocode);
		} else
		{
			System.out.println("Promo Code: None");
		}

		System.out.println("Promo Discount on Extras: " + cf.format(promoCodeDiscount));

		System.out.println(" Total Extra Cost: " + cf.format(totalExtraCost));

		System.out.println(" Tax: " + cf.format(tax));

		System.out.println(" Final Price: " + cf.format(finalPrice));

		System.out.println(" Ticket ID: " + firstAndLastNameLetter + ticketIDNumbers + numberSequence);
	}

}
