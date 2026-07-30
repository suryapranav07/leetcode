int accountBalanceAfterPurchase(int purchaseAmount) {
    const int initialAmount = 100;

    int roundedAmount = ((purchaseAmount+5)/10)*10;


    return initialAmount - roundedAmount;
}
