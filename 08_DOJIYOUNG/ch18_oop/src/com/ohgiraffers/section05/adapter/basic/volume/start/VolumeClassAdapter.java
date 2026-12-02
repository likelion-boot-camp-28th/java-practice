package com.ohgiraffers.section05.adapter.basic.volume.start;

public class VolumeClassAdapter extends VolumeKnobLib implements Volume{

    @Override
    public int percent(){
        return getVolumeLevel() * 10;
    }
}
