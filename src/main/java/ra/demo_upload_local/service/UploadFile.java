package ra.demo_upload_local.service;

import jakarta.servlet.ServletContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class UploadFile {
    @Autowired
    private ServletContext servletContext;

    public String uploadFile(MultipartFile file){
            if(file!=null && !file.isEmpty()){
                //Lay duong dan tuong doi cua thu muc resources
                String realPath = servletContext.getRealPath("resources");

                //Lay duong dan tuyet doi
                File f = new File(realPath);
                if(!f.exists()){
                    f.mkdirs(); //Neu chua co thu muc thi se tao ra
                }
                String pathUpload = f.getAbsolutePath()+"/images/"+file.getOriginalFilename();

                //copy anh len duong dan vua chi ra
                try {
                    file.transferTo(new File(pathUpload));
                    return file.getOriginalFilename();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return "";
    }
}
