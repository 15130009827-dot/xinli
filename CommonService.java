package com.design.common.service;

import com.alibaba.druid.util.StringUtils;
import com.design.pojo.MapResult;
import com.design.pojo.User;
import com.design.user.repository.UserRepository;
import com.design.utils.CommonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Date;

@Service
public class CommonService {

    @Autowired
    private CommonUtils commonUtils;

    @Autowired
    private UserRepository userRepository;

    // 假设 MapResult 和 commonUtils 是您已经定义好的类和工具类
    public MapResult uploadFile(MultipartFile file) {
        if (file == null) {
            return MapResult.build("缺少必要参数：file", false);
        }

        // 将 MultipartFile 转换为 File 对象
        File tempFile = commonUtils.transferToFile(file);

        try {
            // 读取图片
            BufferedImage originalImage = ImageIO.read(tempFile);

            // 创建一个Graphics2D对象来绘制水印
            Graphics2D g2d = originalImage.createGraphics();
            // 暂时移除透明度设置以排除其影响
            // AlphaComposite alphaChannel = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f); // 设置不透明
            // g2d.setComposite(alphaChannel);

            // 设置水印字体和颜色（使用更通用的字体）
            Font watermarkFont = new Font("Serif", Font.BOLD, 36); // 尝试使用更通用的Serif字体
            g2d.setFont(watermarkFont);
            g2d.setColor(Color.GRAY); // 使用黑色以确保文字可见

            // 获取图片的宽度和高度，以确定水印的位置
            int imageWidth = originalImage.getWidth();
            int imageHeight = originalImage.getHeight();

            // 绘制水印文本（确保坐标在图片内）
            String watermarkText = ""; // 使用简单的文本进行测试
            FontMetrics fontMetrics = g2d.getFontMetrics();
            int x = Math.max(0, imageWidth - fontMetrics.stringWidth(watermarkText) - 10); // 防止x坐标超出边界
            int y = Math.max(0, imageHeight - fontMetrics.getHeight() + 10); // 防止y坐标超出边界
            g2d.drawString(watermarkText, x, y);

            // 释放Graphics2D对象
            g2d.dispose();

            // 将修改后的图片写回到临时文件
            File watermarkedFile = new File(tempFile.getParent(), tempFile.getName().replace(".png", "_watermarked.png"));
            ImageIO.write(originalImage, "png", watermarkedFile);

            // 使用带水印的图片进行上传
            String targetPath = "/usr/local/nginx/html/img/";
            long time = new Date().getTime();
            MapResult res = commonUtils.uploadFileToServer(watermarkedFile, "8.130.36.37", 22, "root", "1998ZXCnm", targetPath, time + "_watermarked.png");

            if (res.isSuccess()) {
                return MapResult.build("http://8.130.36.37/download/img/" + time + "_watermarked.png", "上传成功", true);
            } else {
                return MapResult.build("上传失败", false);
            }

        } catch (IOException e) {
            e.printStackTrace();
            return MapResult.build("图片处理失败", false);
        } finally {
            // 清理临时文件（如果需要）
            // 注意：这里应该更加谨慎地处理文件删除，以避免在上传失败时丢失原始文件或水印文件
            // 这里只是简单示例，实际使用时需要根据业务需求来调整
            // tempFile.delete(); // 如果不再需要原始文件，可以删除它
            // 注意：上面创建的水印文件 watermarkedFile 在上传后是否删除取决于您的业务需求
        }
    }

    public MapResult changeUserHeadImg(MultipartFile file, String id) {
        if (file == null) {
            return MapResult.build("缺少必要参数：file" , false);
        }
        if (StringUtils.isEmpty(id)) {
            return MapResult.build("缺少必要参数：id", false);
        }
        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return MapResult.build("没有查询到相关的人员信息", false);
        }
        String targetPath = "/usr/local/nginx/html/img/";
        long time = new Date().getTime();
        MapResult res = commonUtils.uploadFileToServer(commonUtils.transferToFile(file), "8.130.36.37", 22, "root", "1998ZXCnm", targetPath, time+ ".png");
        user.setUserHeadImg("http://8.130.36.37/download/img/"+time+".png");
        userRepository.save(user);
        if (res.isSuccess()) {
            return MapResult.build("上传成功", true);
        }else {
            return MapResult.build("上传失败", true);
        }
    }

    public MapResult uploadVedio(MultipartFile file) {
        if (file == null) {
            return MapResult.build("缺少必要参数：file", false);
        }
        String fullFileName = file.getOriginalFilename();
        String type = fullFileName.substring(fullFileName.lastIndexOf("."));
        String fileName = fullFileName.substring(0, fullFileName.lastIndexOf("."));
        String targetPath = "/usr/local/nginx/html/img/";
        long time = new Date().getTime();
        MapResult res = commonUtils.uploadFileToServer(commonUtils.transferToFile(file, fileName + "_$" + time),"8.130.36.37", Integer.parseInt("22"), "root", "1998ZXCnm", targetPath, fileName + "_$" + time + type);
        if (res.isSuccess()) {
            return MapResult.build("http://8.130.36.37/download/img/" + fileName + "_$" + time + type, "上传成功", true);
        } else {
            return MapResult.build("上传失败", true);
        }
    }

}
