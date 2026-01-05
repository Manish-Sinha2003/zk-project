package com.info;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;

import org.zkoss.image.Image;
import org.zkoss.util.media.Media;
import org.zkoss.zk.ui.Sessions;
import org.zkoss.zk.ui.event.UploadEvent;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Label;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Vlayout;
import org.zkoss.zul.Window;

public class MyComposer extends SelectorComposer<Window>{
    
    @Wire Button Upload;
    @Wire Vlayout pics;
    @Wire Textbox tName;

    @Listen("onUpload=#Upload")
    public void upLoad(UploadEvent event) throws IOException {

        Media media = event.getMedia();

        if (media instanceof Image) {

            org.zkoss.zul.Image image = new org.zkoss.zul.Image();
            image.setContent((Image) media);
            image.setParent(pics);

            String folderPath = Sessions.getCurrent()
                    .getWebApp()
                    .getRealPath("/WEB-INF/resources/store");

            File picDir = new File(folderPath);
            if (!picDir.exists()) {
                picDir.mkdirs();
            }

            String fileName = tName.getValue() + ".jpg";
            File output = new File(picDir, fileName);

            FileOutputStream fos = new FileOutputStream(output);
            fos.write(media.getByteData());
            fos.close();

            String hash = computeHash(media.getByteData(), "SHA-256");


            Label lbl = new Label("SHA-256: " + hash);
            lbl.setStyle("font-weight:bold; font-size:12px; color:blue;");
            lbl.setParent(pics);
            

            Messagebox.show("File Uploaded Successfully!");

        } else {
            Messagebox.show("Not an image: " + media, "Error", Messagebox.OK, Messagebox.ERROR);
        }
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for(byte b : bytes){
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    private String computeHash(byte[] data, String algo) {
        try {
            MessageDigest md = MessageDigest.getInstance(algo);
            byte[] digest = md.digest(data);
            return bytesToHex(digest);
        } catch (Exception e) {
            return "Hash Error";
        }
    }
}
