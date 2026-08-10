/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* createnode(int val) {
    struct ListNode* node=malloc(sizeof(struct ListNode));
    node->val=val;
    node->next=NULL;
    return node;
}
struct ListNode* addTwoNumbers(struct ListNode* l1, struct ListNode* l2) {
    struct ListNode dummy={0, NULL};
    struct ListNode *tail=&dummy;

    int carry=0;

    while (l1||l2||carry) {
        int sum=carry;

        if (l1){
            sum+=l1->val;
            l1=l1->next;
        }

        if (l2){
            sum+=l2->val;
            l2=l2->next;
        }

        carry=sum/10;

        tail->next=createnode(sum%10);
        tail=tail->next;
    }

    return dummy.next;
}

