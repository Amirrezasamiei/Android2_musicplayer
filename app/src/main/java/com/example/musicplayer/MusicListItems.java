package com.example.musicplayer;

public class MusicListItems {
    private final String[] name = {
            "pishroo",
            "mohsen yeganeh",
            "snoop dog",
            "shadmehr",
            "mahasti",
            "mehrad jam",
            "ramin tajangi",
            "gandom",
            "hoossein"
    };
    private final int[] avatar = {
            R.drawable.user2,
            R.drawable.user3,
            R.drawable.user1,
            R.drawable.user4,
            R.drawable.user5,
            R.drawable.user6,
            R.drawable.user7,
            R.drawable.user8,
            R.drawable.user9,
    };

    private final int[] songResId = {

            R.raw.ezel_jenerik,
            R.raw.ezel_jenerik,
            R.raw.ezel_jenerik,
            R.raw.ezel_jenerik,
            R.raw.ezel_jenerik,
            R.raw.ezel_jenerik,
            R.raw.ezel_jenerik,
            R.raw.ezel_jenerik,
            R.raw.ezel_jenerik,


    };

    public String[] getName(){
        return name;
    }
    public int[] getAvatar(){
        return avatar;
    }

    public int[] getSongResId() {
        return songResId;
    }
}