package com.directi.training.lsp.exercice_solution;
public class Duck implements IDuck
{
    @Override
    public void quack()
    {
        System.out.println("Duck quack...");
    }

    @Override
    public void swim()
    {
        System.out.println("Duck swim");
    }
}