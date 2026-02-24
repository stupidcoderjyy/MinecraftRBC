package com.jyy.rbc.NetWork;


public enum RBCStuff
{
    NOTHING(0),
    SERVER_START(1),
    CLIENT_START(2),
    DEBUG_START(-1),
    END(3),
    CLIENT_FAIL(5),
    SERVER_FAIL(6),
    SERVER_WAIT(7),
    CLIENT_WAIT(8),
    SERVER_RESTART(9),
    CLIENT_RESTART(10),
    PASS(11),
    SERVER_STOP_MUSIC_AND_START_GAME(12),
    CLIENT_STOP_MUSIC_AND_START(13),
    CLIENT_RESTART_AFTER_PLAYER_DYE(14),
    CLIENT_PAUSE_AFTER_PLAYER_DYE(15);



    public int meta;

    RBCStuff(int meta)
    {
        this.meta = meta;
    }
}
