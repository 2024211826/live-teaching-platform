package com.ruoyi.education.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 直播平台配置
 *
 * @author ruoyi
 */
@Component
@ConfigurationProperties(prefix = "education.live")
public class EduLiveProperties
{
    private Stream stream = new Stream();

    private Callback callback = new Callback();

    public Stream getStream()
    {
        return stream;
    }

    public void setStream(Stream stream)
    {
        this.stream = stream;
    }

    public Callback getCallback()
    {
        return callback;
    }

    public void setCallback(Callback callback)
    {
        this.callback = callback;
    }

    public static class Stream
    {
        private String signSecret;

        private String pushUrlTemplate;

        private String playUrlTemplate;

        private String recordUrlTemplate;

        private int defaultExpireMinutes = 120;

        private int maxExpireMinutes = 1440;

        public String getSignSecret()
        {
            return signSecret;
        }

        public void setSignSecret(String signSecret)
        {
            this.signSecret = signSecret;
        }

        public String getPushUrlTemplate()
        {
            return pushUrlTemplate;
        }

        public void setPushUrlTemplate(String pushUrlTemplate)
        {
            this.pushUrlTemplate = pushUrlTemplate;
        }

        public String getPlayUrlTemplate()
        {
            return playUrlTemplate;
        }

        public void setPlayUrlTemplate(String playUrlTemplate)
        {
            this.playUrlTemplate = playUrlTemplate;
        }

        public String getRecordUrlTemplate()
        {
            return recordUrlTemplate;
        }

        public void setRecordUrlTemplate(String recordUrlTemplate)
        {
            this.recordUrlTemplate = recordUrlTemplate;
        }

        public int getDefaultExpireMinutes()
        {
            return defaultExpireMinutes;
        }

        public void setDefaultExpireMinutes(int defaultExpireMinutes)
        {
            this.defaultExpireMinutes = defaultExpireMinutes;
        }

        public int getMaxExpireMinutes()
        {
            return maxExpireMinutes;
        }

        public void setMaxExpireMinutes(int maxExpireMinutes)
        {
            this.maxExpireMinutes = maxExpireMinutes;
        }
    }

    public static class Callback
    {
        private boolean signatureEnabled = true;

        private String signSecret;

        private long timestampToleranceSeconds = 300L;

        public boolean isSignatureEnabled()
        {
            return signatureEnabled;
        }

        public void setSignatureEnabled(boolean signatureEnabled)
        {
            this.signatureEnabled = signatureEnabled;
        }

        public String getSignSecret()
        {
            return signSecret;
        }

        public void setSignSecret(String signSecret)
        {
            this.signSecret = signSecret;
        }

        public long getTimestampToleranceSeconds()
        {
            return timestampToleranceSeconds;
        }

        public void setTimestampToleranceSeconds(long timestampToleranceSeconds)
        {
            this.timestampToleranceSeconds = timestampToleranceSeconds;
        }
    }
}
