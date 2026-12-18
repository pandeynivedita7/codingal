public int walkDogs(int hour)
{
    int availableDogs = company.numAvailableDogs(hour);

    int dogsWalked = Math.min(maxDogs, availableDogs);

    company.updateDogs(hour, dogsWalked);

    return dogsWalked;
}