package edu.hitsz.application;

// 音乐控制器（简化版）
public class MusicPlayer {
    private volatile static MusicPlayer musicPlayerInstance;
    private volatile boolean musicOption = true; // 全局音乐开关，默认开启

    private MusicPlayer() {}

    public static MusicPlayer getInstance() {
        if (musicPlayerInstance == null) {
            synchronized (MusicPlayer.class) {
                if (musicPlayerInstance == null) {
                    musicPlayerInstance = new MusicPlayer();
                }
            }
        }
        return musicPlayerInstance;
    }

    /**
     * 统一播放接口：每次调用都会创建一个新的 MusicThread，
     * 根据 loop 参数设置是否循环，根据全局 musicOption 决定是否立即启动线程。
     * 返回创建的 MusicThread，调用者可保存以便后续 stop。
     */
    public MusicThread playMusic(String filename, boolean loop) {
        if (!musicOption)
            return null;
        MusicThread musicThread = new MusicThread(filename);
        musicThread.setLoop(loop);
        musicThread.setMusicOption(musicOption);
        musicThread.start();
        return musicThread;
    }

    /**
     * 播放一次
     */
    public MusicThread playMusicOnce(String filename) {
        if (!musicOption)
            return null;
        return playMusic(filename, false);
    }

    /**
     * 停止指定的音乐线程（通过设置线程内部开关）
     */
    public void stopMusic(MusicThread musicThread) {
        if (musicThread != null) {
            musicThread.setMusicOption(false);
        }
    }

    /**
     * 设置全局音乐开关。
     */
    public void setPlayerOption(boolean musicOption) {
        this.musicOption = musicOption;
    }

    public boolean getPlayerOption() {
        return musicOption;
    }
}
