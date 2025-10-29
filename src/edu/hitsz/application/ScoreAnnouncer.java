// java
package edu.hitsz.application;

import java.util.concurrent.TimeUnit;

/**
 * 简单的 Windows 语音播报工具（使用 PowerShell 调用 SAPI）。
 * 以非阻塞线程执行
 */
public class ScoreAnnouncer {

    public static void announceScore(int score) {
        announce(String.format("太棒了，你达到了%d分", score));
    }

    public static void announce(String text) {
        new Thread(() -> {
            try {
                ProcessBuilder pb = new ProcessBuilder(
                        "powershell",
                        "-Command",
                        "(New-Object -ComObject SAPI.SpVoice).Speak('" + text + "')"
                );
                pb.redirectErrorStream(true);
                Process p = pb.start();
                p.waitFor(5, TimeUnit.SECONDS); // 最多等待 5 秒
            } catch (Exception ignored) {
            }
        }, "score-announcer").start();
    }
}
