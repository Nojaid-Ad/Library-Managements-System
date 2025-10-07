package frame;

public class Frame {

    public static void main(String args[]) {
        DBConnection.createDarkModeRowIfNotExists();
        StaticValues.isDarkMode = DBConnection.loadSettingData();
        
        new BaseFrame();
    }
}
