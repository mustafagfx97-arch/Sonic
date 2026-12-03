package com.sonicdrive.app;
import java.util.*;
import java.text.Normalizer;
final class Catalog {
 static class Entry { String title,artist,uri; Entry(String a,String b,String c){title=a;artist=b;uri=c;} }
 static String norm(String s){ return Normalizer.normalize(s.toLowerCase(Locale.ROOT),Normalizer.Form.NFD).replaceAll("\\p{M}","").replaceAll("[^a-z0-9 ]"," ").replaceAll(" +"," ").trim(); }
 static List<Entry> parse(String text){ List<Entry> out=new ArrayList<>(); for(String line:text.split("\\R")){ String[] p=line.split("\\t",-1); if(p.length!=3)continue; String u=p[2].trim(); if(u.startsWith("https://open.spotify.com/")){String[] a=u.substring("https://open.spotify.com/".length()).split("[/?]",3); if(a.length>=2)u="spotify:"+a[0]+":"+a[1];} if(u.matches("spotify:(track|playlist):[A-Za-z0-9]{22}")&&!p[0].trim().isEmpty())out.add(new Entry(p[0].trim(),p[1].trim(),u)); } return out; }
 static Entry match(List<Entry> list,String q){ q=norm(q); if(q.isEmpty())return null; Entry found=null; for(Entry e:list){String t=norm(e.title), a=norm(e.artist); if(q.equals(t)||q.equals(t+" by "+a)||q.equals(t+" "+a)){if(found!=null&&!found.uri.equals(e.uri))return null;found=e;}} return found; }
}
