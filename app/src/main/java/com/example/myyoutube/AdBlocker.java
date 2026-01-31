package com.example.myyoutube;

import java.util.HashSet;
import java.util.Set;

public class AdBlocker {
    private final Set<String> AD_DOMAINS = new HashSet<>();

    public AdBlocker(MainActivity mainActivity) {
        // YouTube specific ad and tracking domains
        AD_DOMAINS.add("doubleclick.net");
        AD_DOMAINS.add("googleadservices.com");
        AD_DOMAINS.add("googlesyndication.com");
        AD_DOMAINS.add("moatads.com");
        AD_DOMAINS.add("adservice.google.com");
        AD_DOMAINS.add("ytimg.com/yts/jsbin/ad"); // Blocks ad scripts
        AD_DOMAINS.add("google-analytics.com");
        AD_DOMAINS.add("pagead2.googlesyndication.com");
    }

    public boolean isAd(String url) {
        for (String domain : AD_DOMAINS) {
            if (url.contains(domain)) {
                return true;
            }
        }
        return false;
    }

    // THIS IS THE SECRET WEAPON: JavaScript to hide ad elements and skip ads
    public static String getInjectionScript() {
        return "javascript:(function() {" +
                "const style = document.createElement('style');" +
                "style.innerHTML = '" +
                ".video-ads, .ytp-ad-module, .ytp-ad-overlay-container, " +
                "ytd-promoted-video-renderer, ytd-display-ad-renderer, " +
                "ytd-compact-promoted-video-renderer, #masthead-ad, " +
                ".ad-container, .ad-div { display: none !important; }';" +
                "document.head.appendChild(style);" +
                "setInterval(() => {" +
                "  const skipButton = document.querySelector('.ytp-ad-skip-button, .ytp-ad-skip-button-modern');" +
                "  if (skipButton) { skipButton.click(); }" +
                "  const video = document.querySelector('video');" +
                "  if (video && document.querySelector('.ad-showing')) {" +
                "    video.currentTime = video.duration - 0.1;" + // Fast forward ad
                "  }" +
                "}, 500);" +
                "})();";
    }
}

