package ra.demo_upload_local.model.entity;

import org.springframework.web.multipart.MultipartFile;

public class UserProfile {
    private String name;
    private MultipartFile avatar;

    public UserProfile() {
    }

    public UserProfile(String name, MultipartFile avatar) {
        this.name = name;
        this.avatar = avatar;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MultipartFile getAvatar() {
        return avatar;
    }

    public void setAvatar(MultipartFile avatar) {
        this.avatar = avatar;
    }
}
