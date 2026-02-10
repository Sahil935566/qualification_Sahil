package com.example.bfhl.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlService {

    public List<Integer> getFibonacci(int num) {
        if (num < 0) throw new RuntimeException("Number cannot be negative");

        List<Integer> list = new ArrayList<>();
        int a = 0, b = 1;

        for (int i = 0; i < num; i++) {
            list.add(a);
            int next = a + b;
            a = b;
            b = next;
        }
        return list;
    }

    public boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }

    public List<Integer> filterPrimes(List<Integer> nums) {
        List<Integer> res = new ArrayList<>();
        for (int n : nums)
            if (isPrime(n)) res.add(n);
        return res;
    }

    public int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public int getHCF(List<Integer> nums) {
        int res = nums.get(0);
        for (int i = 1; i < nums.size(); i++)
            res = gcd(res, nums.get(i));
        return res;
    }

    public int getLCM(List<Integer> nums) {
        int res = nums.get(0);
        for (int i = 1; i < nums.size(); i++)
            res = (res * nums.get(i)) / gcd(res, nums.get(i));
        return res;
    }
}
