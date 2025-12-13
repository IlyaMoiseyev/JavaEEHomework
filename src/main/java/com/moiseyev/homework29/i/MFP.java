package com.moiseyev.homework29.i;

public class MFP implements Printable, Scannable, Faxable {
  @Override
  public void sendFax() {
    System.out.println("MFP - send fax to some people!");
  }

  @Override
  public void getFax() {
    System.out.println("MFP - accept fax from some people!");
  }

  @Override
  public void print() {
    System.out.println("MFP - it's me!");
  }

  @Override
  public void scan() {
    System.out.println("MFP - scan some document!");
  }
}
