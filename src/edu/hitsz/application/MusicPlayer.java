package edu.hitsz.application;
// 音乐控制器
// 构造音乐线程
// 操纵音乐线程
public class MusicPlayer {
    // 单例模式
    private volatile static MusicPlayer musicPlayerInstance;
    private volatile boolean musicOption = true; // 音乐播放选项
    // 私有化构造方法
    private MusicPlayer() {}
    // 提供一个全局的静态方法，返回该类的唯一实例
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
    // 返回一个 MusicThread 对象，表示正在播放的音乐
    // 传入一个bgm文件
    public MusicThread init(String filename) {
        MusicThread musicThread = new MusicThread(filename);
        boolean loopOpt = false;
        if(filename.equals("src/videos/bgm.wav") || filename.equals("src/videos/bgm_boss.wav")){
            loopOpt = true;
        }
        musicThread.setLoop(loopOpt);
        return musicThread;
    }

    public MusicThread playMusicOnce(String filename) {
        MusicThread musicThread = new MusicThread(filename);
        musicThread.setLoop(false);
        musicThread.setMusicOption(true);
        musicThread.start();
        return musicThread;
    }

    public void stopMusic(MusicThread musicThread) {
        if (musicThread != null) {
            musicThread.setMusicOption(false);
        }
    }

    public void startPlaying(MusicThread musicThread) {
        musicThread.start();
    }

    public void playMusic(MusicThread musicThread) {
        if (musicThread != null) {
            musicThread.setMusicOption(true);
            musicThread.start();
        }
    }

    public void setMusicOption(boolean musicOption) {
        this.musicOption = musicOption;
    }

    public boolean getMusicOption() {
        return musicOption;
    }
}
