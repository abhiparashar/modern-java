package com.modernJava.practice.sealed;

import java.util.List;
import java.util.function.Function;

/**
 * PRACTICE: Sealed Classes & Interfaces
 * ======================================
 * Design and implement sealed hierarchies for the scenarios below.
 * Reference: src/main/java/com/modernJava/sealed/SealedExamples.java
 */
public class SealedPractice {

    // -------------------------------------------------------------------------
    // Exercise 1 — Model a payment method
    // Sealed interface: PaymentMethod
    // Permitted types:
    //   CreditCard(String cardNumber, String holder, int cvv)
    //   BankTransfer(String iban, String bankName)
    //   Crypto(String walletAddress, String coin)
    //
    // Write: String mask(PaymentMethod pm) — returns a safe, masked description:
    //   CreditCard  → "CARD ending in XXXX, holder: name"
    //   BankTransfer → "IBAN: XX...XXXX (last 4 shown), bank: bankName"
    //   Crypto      → "coin wallet: first6...last4"
    // -------------------------------------------------------------------------
    // TODO: sealed interface PaymentMethod permits ...

    // TODO: static String mask(PaymentMethod pm)


    // -------------------------------------------------------------------------
    // Exercise 2 — Expression tree (recursive sealed type)
    // Sealed interface: Expr
    // Permitted types:
    //   Literal(double value)
    //   Add(Expr left, Expr right)
    //   Sub(Expr left, Expr right)
    //   Mul(Expr left, Expr right)
    //   Div(Expr left, Expr right)
    //   Neg(Expr operand)
    //
    // Write:
    //   double eval(Expr e)        — evaluates the expression
    //   String toInfix(Expr e)     — converts to "(a + b)" style infix string
    // -------------------------------------------------------------------------
    // TODO: sealed interface Expr permits ...

    // TODO: static double eval(Expr e)
    // TODO: static String toInfix(Expr e)


    // -------------------------------------------------------------------------
    // Exercise 3 — Generic Result type (like Haskell's Either)
    // Sealed interface: Result<T>
    // Permitted types: Ok<T>(T value), Err<T>(String message)
    //
    // Write these methods ON the Result interface using default methods:
    //   boolean isOk()
    //   T getOrElse(T fallback)
    //   <U> Result<U> map(Function<T, U> mapper)   — maps Ok, passes Err through
    // -------------------------------------------------------------------------
    // TODO: sealed interface Result<T> permits Ok, Err


    public static void main(String[] args) {
        // Exercise 1
        // System.out.println(mask(new CreditCard("4111111111111234", "Alice", 123)));
        // System.out.println(mask(new BankTransfer("GB29NWBK60161331926819", "Barclays")));
        // System.out.println(mask(new Crypto("0xABCDEF123456789ABCDEF", "ETH")));

        // Exercise 2
        // Expr expr = new Div(new Add(new Literal(10), new Neg(new Literal(2))), new Literal(4));
        // System.out.println(eval(expr));     // (10 + -2) / 4 = 2.0
        // System.out.println(toInfix(expr));  // ((10.0 + (-2.0)) / 4.0)

        // Exercise 3
        // Result<Integer> ok  = new Ok<>(42);
        // Result<Integer> err = new Err<>("oops");
        // System.out.println(ok.isOk());             // true
        // System.out.println(ok.getOrElse(-1));      // 42
        // System.out.println(err.getOrElse(-1));     // -1
        // System.out.println(ok.map(x -> x * 2));    // Ok[value=84]
        // System.out.println(err.map(x -> x * 2));   // Err[message=oops]

        System.out.println("Uncomment exercises as you complete them!");
    }
}
