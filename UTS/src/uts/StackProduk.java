/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts;

import java.util.Stack;

/**
 *
 * @author Annisa Zahra Zahira
 */
public class StackProduk {
    Stack<Produk> stack = new Stack<>();

    public void tambahProduk(Produk p) {

        stack.push(p);

    }

    public Produk hapusProduk() {

        if(!stack.isEmpty()) {

            return stack.pop();

        }

        return null;
    }

    public Stack<Produk> getData() {

        return stack;

    }
}
