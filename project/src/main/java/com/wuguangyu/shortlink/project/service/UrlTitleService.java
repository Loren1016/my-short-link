package com.wuguangyu.shortlink.project.service;

import java.io.IOException;

/**
 * url 标题接口层
 */
public interface UrlTitleService {

    /**
     * 根据url 获取标题
     * @param url 网站地址
     * @return 网站标题
     */
    String getTitleByUrl(String url) throws IOException;
}
