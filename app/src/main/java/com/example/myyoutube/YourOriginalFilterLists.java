// File: com/example/myyoutube/YourOriginalFilterLists.java
package com.example.myyoutube;

import java.util.Arrays;
import java.util.List;

public class YourOriginalFilterLists { // Make it public if accessed from AdBlocker in the same package
    public static final List<String> GOOGLE_AD_HOSTS = Arrays.asList(
            // --- Google & DoubleClick ---
            "doubleclick.net", "ad.doubleclick.net", "googleads.g.doubleclick.net",
            "securepubads.g.doubleclick.net", "stats.g.doubleclick.net", "cm.g.doubleclick.net",
            "googlesyndication.com", "pagead2.googlesyndication.com", "tpc.googlesyndication.com",
            "googleadservices.com", "partner.googleadservices.com", "adservice.google.com",
            // "www.google.com/ads/", // This is a path, not just a host. Handle in URL patterns.
            "www.googleadservices.com", "www.googletagservices.com",
            "www.googletagmanager.com", "imasdk.googleapis.com", "video-stats.l.google.com",
            "admob.google.com", // "analytics.google.com", // Often useful, be careful blocking
            "fundingchoicesmessages.google.com",
            // --- gstatic (ad-related) ---
            // "www.gstatic.com/ads/", // Path, handle in URL patterns
            "ad.cs.gstatic.com", // "csi.gstatic.com/csi", // Path
            // --- YouTube Ads ---
            "ads.youtube.com", "s0.2mdn.net", "s1.2mdn.net",
            // --- Other Major Ad Networks & Trackers (Sample from your list) ---
            "ads.rubiconproject.com", "fastlane.rubiconproject.com", "rubiconproject.com",
            "ads.pubmatic.com", "showads.pubmatic.com", "pubmatic.com",
            "ads.yahoo.com", "ads.yldmgrimg.net",
            "pixel.advertising.com", "ads.aol.com",
            "ib.adnxs.com", "secure.adnxs.com", "adnxs.com",
            "ads.indexexchange.com", "as-sec.casalemedia.com", "indexexchange.com", "casalemedia.com",
            "amazon-adsystem.com", "aax.amazon-adsystem.com",
            "ads.openx.net", "rtb.openx.net", "openx.net",
            "ads.smartadserver.com", "smartadserver.com",
            "ads.stickyadstv.com", "stickyadstv.com",
            "contextweb.com", "bid.contextweb.com",
            "gum.criteo.com", "static.criteo.net", "criteo.com", "criteo.net",
            "ads.creative-serving.com", "ads.adthrive.com",
            // --- Social Media Ad-Related ---
            "connect.facebook.net",
            // "static.xx.fbcdn.net/rsrc.php/v3/yz/r/", // Path
            "ads-api.twitter.com", "t.co",
            // --- General Ad Tech & Tracking (Sample) ---
            "d.adroll.com", "s.adroll.com", "adroll.com",
            "cdn.taboola.com", "images.taboola.com", "taboola.com",
            "widgets.outbrain.com", "odb.outbrain.com", "outbrain.com",
            "ads.scorecardresearch.com", "sb.scorecardresearch.com", "scorecardresearch.com",
            "quantserve.com", "pixel.quantserve.com", "ads.quantcast.com", "quantcast.com",
            "rlcdn.com", "idsync.rlcdn.com",
            "track.adform.net", "adform.net",
            "trends.revcontent.com", "revcontent.com",
            "beacon.krxd.net", "cdn.krxd.net", "krxd.net",
            "disqusads.com",
            "ad.360yield.com", "360yield.com",
            "u.bidswitch.net", "bidswitch.net"
            // Add the rest of your hosts. Some entries like "www.google.com/ads/" are paths, not hosts.
    );

    public static final List<String> GOOGLE_AD_URL_PATTERNS = Arrays.asList(
            // Keywords/Substrings - use with caution, can have false positives
            "googleads", "pagead", "doubleclick", "googlesyndication", "adsales", "adserver",
            // Common Ad Paths/Parameters
            "/ads/", "/ad/", "/advert/", "/advertisement/", "/bannerads/",
            "/doubleclick/adj/", "/adpage/",
            "&adurl=", "/gpt.js", "/pubads_impl",
            "googletagservices.com/tag/js/gpt.js",
            "securepubads.g.doubleclick.net/tag/js/gpt.js",
            "adservice.google.com/adsid/",
            "pagead2.googlesyndication.com/pagead/show_ads.js",
            // "googletagmanager.com/gtm.js", // Often used for analytics too
            "imasdk.googleapis.com/js/sdkloader/",
            // Patterns from your original list
            "/paged/", "/adsense/", "/gpt/", "/dcm/",
            "/googletagservices.com/", "/gampad/", "/simgad/",
            "/securepubads.g.doubleclick.net/", "/afs.googlesyndication.com/",
            "/adservice.google.com/", "/adsbygoogle.js", "/show_ads.js",
            "/ads?client=", "&iu=", "&impl=", "&gdfp_req=", "&GAMID=",
            "&ad_slot=", "&format= VigLink", "&output=js", "//tpc.googlesyndication.com/",
            "/SponsoredLink", "/SponsoredResults", "sponsored-links",
            "sponsered", // Common misspelling
            "cdn.ampproject.org/v0/amp-ad",
            "cdn.ampproject.org/v0/amp-auto-ads",
            // Specific paths from your host list
            "www.google.com/ads/", "www.gstatic.com/ads/", "csi.gstatic.com/csi",
            "static.xx.fbcdn.net/rsrc.php/v3/yz/r/" // Example, very specific
            // Add the rest of your URL patterns.
    );
}