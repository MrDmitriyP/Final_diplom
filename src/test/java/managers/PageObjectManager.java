package managers;

import lombok.AllArgsConstructor;
import lombok.Data;
import pages.AdvertPage;
import pages.CreateAdvertPage;
import pages.HomePage;
import pages.ModalWindowPage;
import pages.ProfilePage;

@Data
@AllArgsConstructor
public class PageObjectManager {

    private ModalWindowPage modalWindow;
    private AdvertPage advertPage;
    private CreateAdvertPage createAdvertPage;
    private HomePage homePage;
    private ProfilePage profilePage;

    public PageObjectManager(){
        this.advertPage = new AdvertPage();
        this.homePage = new HomePage();
        this.createAdvertPage = new CreateAdvertPage();
        this.modalWindow = new ModalWindowPage();
        this.profilePage = new ProfilePage();
    }

}
