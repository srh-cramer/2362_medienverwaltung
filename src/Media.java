public class Media {
    private String title;
    private int year;
    private boolean available;

    public Media(String title, int year) {
        this.title = title;
        this.year = year;
        this.available = true;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isEmpty()){
            System.err.println("Title may not be empty.");
            return;
        }
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isAvailable(){
        return available;
    }

    public void rent(){
        if (available){
            available = false;
        } else {
            System.err.println("Media " + this.title + " is already rented.");
        }
    }

    public void giveBack(){
        available = true;
    }

    @Override
    public String toString() {
        return "Titel: " + title + ", Jahr: " + year;
    }
}
