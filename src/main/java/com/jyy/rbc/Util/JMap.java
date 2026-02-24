package com.jyy.rbc.Util;

import java.util.ArrayList;
import java.util.List;

public class JMap<K,V>
{
    private final List<K> KEYS = new ArrayList<>();
    private final List<V> DATA = new ArrayList<>();

    public void put(K key,V data)
    {
        KEYS.add(key);
        DATA.add(data);
    }

    public List<K> getKeyList()
    {
        return KEYS;
    }

    public List<V> getDataList()
    {
        return DATA;
    }

    public V getData(K key)
    {
        return DATA.get(KEYS.indexOf(key));
    }

    public void setData(K key,V data)
    {
        int index = KEYS.indexOf(key);
        if (index <= KEYS.size() && index >= 0) { DATA.set(KEYS.indexOf(key),data);}
    }

    public void clear()
    {
        DATA.clear();
        KEYS.clear();
    }
}
