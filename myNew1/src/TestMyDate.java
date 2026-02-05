public class TestMyDate {
	private int day;
	private int month;
	private int year;
	public String MyDate(int day, int month, int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}
	public String toString() {
		return String.format("%04d-%02d-%02d", year, month, day); // Yıl-Ay-Gün formatı
	}
	public void incrementDay(){
		incrementDay(1);
	}
	public void incrementDay(int days){
		day += days;
		normalizeDate();
	}
	public void decrementDay(){
		decrementDay(1);
	}
	public void decrementDay(int days){
		day -= days;
		normalizeDate();
	}
	public void incrementMonth(){
		incrementMonth(1);
	}
	public void incrementMonth(int months){
		month += months;
		normalizeDate();
	}
	public void decrementMonth(){
		decrementMonth(1);
	}
	public void decrementMonth(int months){
		month -= months;
		normalizeDate();
	}
	public void incrementYear(){
		incrementYear(1);
	}
	public void incrementYear(int years){
		year += years;
		normalizeDate();
	}
	public void decrementYear(){
		decrementYear(1);
	}
	public void decrementYear(int years){
		year -= years;
		normalizeDate();
	}
	public boolean isBefore(MyDate other){
		if(year < other.year){
			return true;
		} else if (year > other.year) {
			return false;
		} else if (month < other.month) {
			return true;
		} else if (month > other.month) {
			return false;
		} else {
			return day < other.day;
		}
	}
	public boolean isAfter(MyDate other){
		return other.isBefore(this);
	}
	public int dayDifference(MyDate other) {
		long thisDays = toDays();
		long otherDays = other.toDays();
		return (int) (thisDays - otherDays);
	}

	private long toDays() {
		long totalDays = year * 365 + (year / 4 - year / 100 + year / 400);
		int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 30, 31, 30, 31};
		for (int i = 1; i < month; i++) {
			totalDays += daysInMonth[i];
		}
		if (month > 2 && isLeapYear(year)) {
			totalDays++;
		}
		totalDays += day; // gün eklendi.
		return totalDays;
	}
	private void normalizeDate() {
		while (month > 12) {
			month -= 12;
			year++;
		}
		while (month < 1) {
			month += 12;
			year--;
		}
		int maxDays = getMaxDaysInMonth(month, year);
		while (day > maxDays) {
			day -= maxDays;
			month++;
			if (month > 12) {
				month = 1;
				year++;
			}
			maxDays = getMaxDaysInMonth(month, year);
		}
		while (day < 1) {
			month--;
			if (month < 1) {
				month = 12;
				year--;
			}
			maxDays = getMaxDaysInMonth(month, year);
			day += maxDays;
		}
	}
	private int getMaxDaysInMonth(int month, int year) {
		switch (month) {
			case 4:
			case 6:
			case 9:
			case 11:
				return 30;
			case 2:
				if (isLeapYear(year)) {
					return 29;
				} else {
					return 28;
				}
			default:
				return 31;
		}
	}

	private boolean isLeapYear(int year) {
		return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
	}


	public static void main(String[] args) {
		MyDate date = new MyDate(28,2,2017);
		
		String strRep = date.toString();
		System.out.println(strRep);
		//Expected output: 2017-02-28
		
		date.incrementDay();
		System.out.println(date.toString());
		//Expected output: 2017-03-01
		
		
		date.incrementYear(3);
		System.out.println(date.toString());
		//Expected output: 2020-03-01
		
		date.decrementDay();
		System.out.println(date.toString());
		//Expected output: 2020-02-29
		
		date.decrementYear();
		System.out.println(date.toString());
		//Expected output: 2019-02-28
		
		date.decrementMonth();
		System.out.println(date.toString());
		//Expected output: 2019-01-28		

		
		date.incrementDay(3);
		System.out.println(date.toString());
		//Expected output: 2019-01-31		
		
		date.decrementMonth(2);
		System.out.println(date.toString());
		//Expected output: 2018-11-30		
		
		date.decrementDay(30);
		System.out.println(date.toString());
		//Expected output: 2018-10-31			

		date.incrementMonth(16);
		System.out.println(date.toString());
		//Expected output: 2020-02-29		
	
		date.decrementYear(4);
		System.out.println(date.toString());
		//Expected output: 2016-02-29
	
		date.incrementMonth();
		System.out.println(date.toString());
		//Expected output: 2016-03-29		

		date.incrementYear();
		System.out.println(date.toString());
		//Expected output: 2017-03-29		
		
		MyDate anotherDate = new MyDate(28,2,2017);
		
		boolean before = date.isBefore(anotherDate);
		System.out.println(date.toString()+ " is before " + anotherDate.toString()+ " : " + before);
		//Expected output: 2017-03-29 is before 2017-02-28 : false		
		
		boolean after = date.isAfter(anotherDate);
		System.out.println(date.toString()+ " is after " + anotherDate.toString()+ " : " + after);
		//Expected output: 2017-03-29 is after 2017-02-28 : true
		
		int dayDiff = date.dayDifference(anotherDate);
		System.out.println("Day difference between " + date.toString()+ " and " + anotherDate.toString()+ " is " + dayDiff);
		//Expected output: Day difference between 2017-03-29 and 2017-02-28 is 29
			

	}

}
