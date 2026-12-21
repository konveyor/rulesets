package com.example;

import com.gargoylesoftware.htmlunit.WebClient;

// old HtmlUnit package names (renamed to org.htmlunit in Boot 3.4)
public class LegacyWebClientFactory {

    public WebClient createWebClient() {
        return new WebClient();
    }
}
